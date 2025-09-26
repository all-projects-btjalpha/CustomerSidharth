package com.customersiddharth.Fragment

import android.Manifest
import android.app.AlertDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import android.os.Looper
import android.provider.Settings
import android.util.Log
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.core.view.GravityCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.customersiddharth.Adapter.ProductListAdapter
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.MVVM.APIModel.ProductList.ProductListRequest
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentHomeBinding
import com.google.android.gms.location.*
import com.google.android.material.navigation.NavigationView
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>(), NavigationView.OnNavigationItemSelectedListener {

    @Inject
    lateinit var viewModel: AuthViewModel

    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var latitude: Double? = null
    private var longitude: Double? = null
    private val productListAdapter by lazy {
        ProductListAdapter(onClick = {
            val action = HomeFragmentDirections.actionHomeFragmentToProductDetailsFragment(it.pid)
            findNavController().navigate(action)
        })
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentHomeBinding = FragmentHomeBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupNavigationDrawer()

        // Initialize FusedLocationProviderClient
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())

        // Request Location Permission
        requestLocationPermission()

        viewModel.productListFun(ProductListRequest("1"))
        setAdapter()

        productListObserver()
    }

    private fun setupNavigationDrawer() {
        binding.navigationView.setNavigationItemSelectedListener(this)

        binding.drawericon.setOnClickListener {
            binding.drawerLayout.openDrawer(GravityCompat.START)
        }
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.nav_finance -> {
                findNavController().navigate(R.id.action_homeFragment_to_financeAdharVerifyFragment)
               // Toast.makeText(requireContext(), "Finance clicked", Toast.LENGTH_SHORT).show()
            }
            R.id.nav_Summary -> {
                findNavController().navigate(R.id.action_homeFragment_to_customerListFragment)
               // Toast.makeText(requireContext(), "Summary clicked", Toast.LENGTH_SHORT).show()
            }
            R.id.nav_log_out->{
                MySharedPreferences(requireContext()).clearSharedPreferences()
                findNavController().navigate(R.id.action_homeFragment_to_loginFragment)
            }
            R.id.nav_dashboard->{
                findNavController().navigate(R.id.action_homeFragment_to_dashBoardFragment)
            }
            R.id.nav_emi_list->{
                findNavController().navigate(R.id.action_homeFragment_to_allEmiListFragment)
            }
        }
        binding.drawerLayout.closeDrawer(GravityCompat.START)
        return true
    }

    private fun setAdapter() {
        binding.rvProduct.apply {
            adapter = productListAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }

    private fun productListObserver() {
        viewModel.productListLiveData.observe(viewLifecycleOwner) {
            productListAdapter.submitList(it.products)

        }
    }
    private fun requestLocationPermission() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) == PackageManager.PERMISSION_GRANTED
        ) {
            // Permission already granted, fetch location
            fetchCurrentLocation()
        } else {
            // Check if the user has previously denied the permission
            if (ActivityCompat.shouldShowRequestPermissionRationale(
                    requireActivity(),
                    Manifest.permission.ACCESS_FINE_LOCATION
                )
            ) {
                // Show rationale dialog if needed
                locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            } else {
                // Directly launch the location permission dialog
                locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
            }
        }
    }



    private val locationPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            // Permission granted
            fetchCurrentLocation()
        } else {
            // Permission explicitly denied, show exit dialog
            showPermissionDeniedDialog()
        }
    }
    private fun fetchCurrentLocation() {
        if (!isLocationEnabled()) {
            checkLocationSettings()
            return
        }

        try {
            fusedLocationClient.lastLocation.addOnSuccessListener { location: Location? ->
                if (location != null) {
                    latitude = location.latitude
                    longitude = location.longitude
                    Log.d("Location", "Latitude: $latitude, Longitude: $longitude")
                } else {
                    Log.d("Location", "Last known location is null. Fetching updated location...")
                    fetchUpdatedLocation()
                }
            }
        } catch (e: SecurityException) {
            Log.e("LocationError", "Permission not granted")
        }
    }

    private fun showPermissionDeniedDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("Location Permission Denied")
            .setMessage("This app requires location access to function. Please grant permission or the app will close.")
//            .setPositiveButton("Grant Permission") { _, _ ->
//                // Redirect to app settings for manual permission granting
//                val intent = Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS).apply {
//                    data = android.net.Uri.fromParts("package", requireActivity().packageName, null)
//                }
//                startActivity(intent)
//            }
            .setNegativeButton("Exit App") { _, _ ->
                // Close the app
                requireActivity().finish()
            }
            .setCancelable(false)
            .show()
    }


    private fun isLocationEnabled(): Boolean {
        val locationManager = requireContext().getSystemService(Context.LOCATION_SERVICE) as LocationManager
        return locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER) ||
                locationManager.isProviderEnabled(LocationManager.NETWORK_PROVIDER)
    }

    private fun checkLocationSettings() {
        if (!isLocationEnabled()) {
            AlertDialog.Builder(requireContext())
                .setTitle("Enable Location")
                .setMessage("Your location services are disabled. Please enable them to proceed.")
                .setPositiveButton("Settings") { _, _ ->
                    startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
                }
                .setCancelable(false)
                .show()
        }
    }
    private fun fetchUpdatedLocation()
    {
        val locationRequest = LocationRequest.Builder(
            Priority.PRIORITY_HIGH_ACCURACY, 1000
        ).setMaxUpdates(1).build()

        val locationCallback = object : LocationCallback() {
            override fun onLocationResult(locationResult: LocationResult) {
                val location = locationResult.lastLocation
                if (location != null) {
                    latitude = location.latitude
                    longitude = location.longitude
                    Log.d("Location", "Latitude: $latitude, Longitude: $longitude")
                } else {
                    Toast.makeText(requireContext(), "Unable to fetch updated location", Toast.LENGTH_SHORT).show()
                }
            }
        }

        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // TODO: Consider calling
            //    ActivityCompat#requestPermissions
            // here to request the missing permissions, and then overriding
            //   public void onRequestPermissionsResult(int requestCode, String[] permissions,
            //                                          int[] grantResults)
            // to handle the case where the user grants the permission. See the documentation
            // for ActivityCompat#requestPermissions for more details.
            return
        }
        fusedLocationClient.requestLocationUpdates(
            locationRequest,
            locationCallback,
            Looper.getMainLooper()
        )
    }
}
