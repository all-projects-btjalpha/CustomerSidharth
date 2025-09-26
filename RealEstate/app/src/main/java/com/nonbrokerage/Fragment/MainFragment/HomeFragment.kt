package com.nonbrokerage.Fragment.MainFragment

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.ContentValues.TAG
import android.content.Context
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.Base.MySharedPreferences
import com.nonbrokerage.DialogBox.Location.StateSelectDialogFragment
import com.nonbrokerage.MVVM.APIModel.HomeModel.HomePageRequest
import com.nonbrokerage.MVVM.APIModel.NearEstate.NearEstateRequest
import com.nonbrokerage.MVVM.ViewModel.AuthViewModel
import com.nonbrokerage.MVVM.ViewModel.MainViewModel

import com.nonbrokerage.Model.HomeFilterModel
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.tasks.OnCompleteListener
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.messaging.messaging
import com.nonbrokerage.MVVM.APIModel.FCM.FCMRequest

import com.nonbrokerage.MVVM.APIModel.Notification.NotificationScreen.NotificationCheckRequest
import com.nonbrokerage.R
import com.nonbrokerage.adapters.HomeExploreNearbyAdapter
import com.nonbrokerage.adapters.HomeExploreOtherStateAdapter
import com.nonbrokerage.adapters.HomeFeaturedAdapter
import com.nonbrokerage.adapters.HomeFilterOptionsAdapter
import com.nonbrokerage.adapters.HomeTopEstateOwnerAdapter
import com.nonbrokerage.adapters.HomeTopLocationAdapter
import com.nonbrokerage.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class HomeFragment : BaseFragment<FragmentHomeBinding>() {

    lateinit var auth : FirebaseAuth
    lateinit var firestore : FirebaseFirestore

    @Inject
    lateinit var viewModel: MainViewModel

    @Inject
    lateinit var authViewModel: AuthViewModel

    private val homeFilterList = ArrayList<HomeFilterModel>().apply {
        add(HomeFilterModel("House"))
        add(HomeFilterModel("Apartment"))
        add(HomeFilterModel("Pay Rent"))
        add(HomeFilterModel("Add your property"))
    }


    private val homeFilterOptionsAdapter by lazy {
        HomeFilterOptionsAdapter(onClick = {

            if (it == "Pay Rent") {
                val action =
                    HomeFragmentDirections.actionHomeFragmentToPaymentVerificationFragment()
                findNavController().navigate(action)
            } else if (it == "Add your property") {
                val action =
                    HomeFragmentDirections.actionHomeFragmentToPaymentVerificationFragment()
                findNavController().navigate(action)
            } else {
                val action = HomeFragmentDirections.actionHomeFragmentToSearchFragment(it)
                findNavController().navigate(action)
            }


        })
    }
    private val topLocationAdapter by lazy {
        HomeTopLocationAdapter(onClick = {
            val action =
                HomeFragmentDirections.actionHomeFragmentToSearchFragment(it.state_data.name)
            findNavController().navigate(action)
        })
    }
    private val topEstateOwnerAdapter = HomeTopEstateOwnerAdapter(onClick = {
        val action = HomeFragmentDirections.actionHomeFragmentToTopUserProfileFragment(it.uid)
        findNavController().navigate(action)
    })
    private val exploreNearbyAdapter = HomeExploreNearbyAdapter(onClick = {
        val action = HomeFragmentDirections.actionHomeFragmentToDetailFullFragment(it.property_id)
        findNavController().navigate(action)
    }, clickOnLike = {
        addToWishListBaseAPI(it.property_id)
    }, clickOnUnLike = {
        removeToWishListBaseAPI(it.property_id)
    })


    private val exploreOtherStateAdapter by lazy {
        HomeExploreOtherStateAdapter(onClick = {
            val action =
                HomeFragmentDirections.actionHomeFragmentToDetailFullFragment(it.property_id)
            findNavController().navigate(action)
        }, clickOnLike = {
            addToWishListBaseAPI(it.property_id)
        }, clickOnUnLike = {
            removeToWishListBaseAPI(it.property_id)
        })
    }


    private val featuredAdapter by lazy {
        HomeFeaturedAdapter(onClick = {
            val action =
                HomeFragmentDirections.actionHomeFragmentToDetailFullFragment(it.property_id)
            findNavController().navigate(action)
        }, clickOnUnLike = {
            removeToWishListBaseAPI(it.property_id)
        }, clickOnLike = {
            addToWishListBaseAPI(it.property_id)
        })
    }


    // Location
    private val LOCATION_PERMISSION_REQUEST_CODE = 1
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private lateinit var geocoder: Geocoder


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentHomeBinding = FragmentHomeBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        auth = FirebaseAuth.getInstance()
        firestore = FirebaseFirestore.getInstance()


        userEstateAIP("Delhi")
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())
        geocoder = Geocoder(requireContext(), Locale.getDefault())


        // User Info
        val sharedPreferences = MySharedPreferences(requireContext())
        binding.homeName.text = uppercaseLowerCase(sharedPreferences.getUserName().toString())
        Glide.with(requireContext()).load(MySharedPreferences(requireContext()).getUserImage())
            .placeholder(R.drawable.user_avatar).into(binding.homeProfileImage)

        binding.ivNotification.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_notificationListFragment)
        }
        binding.homeProfileImage.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_profileFragment)
        }

        binding.featuredStateViewAll.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_featuredListFeaturedEstateFragment2)
        }

        binding.tvTopLocationExplore.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_topLocationsFragment)
        }

        binding.cardViewSearch.setOnClickListener {
            val action = HomeFragmentDirections.actionHomeFragmentToSearchFragment(" ")
            findNavController().navigate(action)
        }

        binding.homeProfileImage.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_profileFragment)
        }

        binding.tvTopOwnersExplore.setOnClickListener {
            findNavController().navigate(R.id.action_homeFragment_to_topEstateOwnerFragment2)
        }

        binding.cardLocations.setOnClickListener {
            StateSelectDialogFragment(onItemSelected = {
                binding.tvUserLocations.text = it.name
                userEstateAIP(it.name)
            }).show(parentFragmentManager, "StateDialogBox")
        }






        checkLocationPermission()
        homeAPIsFun()
        setAllAdapter()
        estateAPIsResponse()
        homeApiResponse()
        setHomeFilterAdapter()
        createNotificationChannel()
        askNotificationPermission()
        firebaseMessagingService()
        checkNotificationApi()
        observeNotificationCheckResponse()

    }


    private fun setHomeFilterAdapter() {
        binding.rvHomeFilter.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = homeFilterOptionsAdapter
        }
        homeFilterOptionsAdapter.submitList(homeFilterList)
    }

    private fun getLastKnownLocation() {
        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED && ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            return
        }

        fusedLocationClient.lastLocation
            .addOnCompleteListener(requireActivity()) { task ->
                if (task.isSuccessful && task.result != null) {
                    val location = task.result
                    val latitude = location.latitude
                    val longitude = location.longitude
                    val userState = getUserState(LatLng(latitude, longitude))
                    userEstateAIP(userState)
                    binding.tvUserLocations.text = userState
                } else {
                    userEstateAIP("Delhi")
                }
            }
    }


    private fun homeAPIsFun() {
        val uid = MySharedPreferences(requireContext()).getToken()
        if (uid != null) {
            Log.d("uid123456", uid)
            viewModel.homePageVM(HomePageRequest(uid))
        }
    }

    private fun userEstateAIP(userState: String) {
        val uid = MySharedPreferences(requireContext()).getToken()
        if (uid != null) {
            viewModel.homePageVM(HomePageRequest(uid))
            authViewModel.nearEstateViewModel(NearEstateRequest(uid, userState))
        }
    }


    private fun setAllAdapter() {
        //Featured
        binding.rvFeaturedScroll.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvFeaturedScroll.adapter = featuredAdapter
        //locations Adapter
        binding.rvTopLocation.apply {
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = topLocationAdapter
        }
        // Owner Adapter
        binding.rvTopEstateOwners.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.rvTopEstateOwners.adapter = topEstateOwnerAdapter

        //Other estate
        binding.rvExploreNearbyEstates.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvExploreNearbyEstates.adapter = exploreNearbyAdapter

        binding.rvExploreOtherEstates.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvExploreOtherEstates.adapter = exploreOtherStateAdapter


    }


    private fun estateAPIsResponse() {
        // estate
        Log.d("Near123", "Near123")
        authViewModel.nearEstateRequestLiveData.observe(viewLifecycleOwner) { response ->

            Log.d("Near123", "status: ${response.status}")
            if (response.status == "success") {
                try {
                    val nearbyEstates = response.user_estates_property.getOrNull(0)?.properties
                    val otherEstates =
                        response.user_estates_property.getOrNull(0)?.remaining_properties

                    // Check if the nearby estates data is empty
                    if (nearbyEstates?.size == 0) {
                        binding.tvExploreNearbyEstates.visibility = View.GONE
                        exploreNearbyAdapter.submitList(nearbyEstates)
                    } else {
                        binding.tvExploreNearbyEstates.visibility = View.VISIBLE
                        exploreNearbyAdapter.submitList(nearbyEstates)
                        Log.d("Near123", "Near123: $nearbyEstates")
                    }

                    // Populate other states data if available
                    otherEstates?.let {
                        exploreOtherStateAdapter.submitList(it)
                    }

                    val otherStateProperties =
                        response.user_estates_property.getOrNull(1)?.remaining_properties
                    otherStateProperties?.let {
                        exploreOtherStateAdapter.submitList(it)

                    }

                } catch (e: Exception) {
                    Log.e("EstateAPI", "Error processing estate data", e)
                }
            }
        }
    }

    private fun homeApiResponse() {
        viewModel.homeLiveData.observe(viewLifecycleOwner) {
            if (it.status == "success") {
                topLocationAdapter.submitList(it.top_location)
                topEstateOwnerAdapter.submitList(it.top_users)
                featuredAdapter.submitList(it.featured_properties)
                //Simmer Effect
                binding.homePageSimmer.visibility = View.GONE
                binding.homePage.visibility = View.VISIBLE

            }
        }
    }


    private fun checkLocationPermission() {
        if (ContextCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.ACCESS_FINE_LOCATION
            )
            != PackageManager.PERMISSION_GRANTED
        ) {

            ActivityCompat.requestPermissions(
                requireActivity(),
                arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
                LOCATION_PERMISSION_REQUEST_CODE
            )
        } else {
            getLastKnownLocation()
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<String>,
        grantResults: IntArray
    ) {
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE) {
            if ((grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED)) {
                getLastKnownLocation()
            } else {
                // Permission denied
                Toast.makeText(requireContext(), "Location permission denied", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }


    private fun getUserState(location: LatLng): String {
        val addresses: List<Address>? =
            geocoder.getFromLocation(location.latitude, location.longitude, 1)
        return addresses!![0].locality
    }

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission(),
    ) { isGranted: Boolean ->
        if (isGranted) {
        } else {
        }
    }


    private fun askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    requireContext(),
                    Manifest.permission.POST_NOTIFICATIONS
                ) ==
                PackageManager.PERMISSION_GRANTED
            ) {
            } else if (shouldShowRequestPermissionRationale(Manifest.permission.POST_NOTIFICATIONS)) {
            } else {
                requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }


    private fun createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelId = "default_channel_id"
            val channelName = "Default Channel"
            val importance = NotificationManager.IMPORTANCE_DEFAULT
            val notificationChannel = NotificationChannel(channelId, channelName, importance)
            val notificationManager =
                activity?.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(notificationChannel)
        }
    }

    private fun fireBaseFCMApi(fcm: String) {
        val uid = MySharedPreferences(requireContext()).getToken()
        if (uid != null) {
            authViewModel.firebaseFCMViewModel(FCMRequest(fcm, uid))
        }

    }

    private fun firebaseMessagingService() {
        Firebase.messaging.token.addOnCompleteListener(OnCompleteListener { task ->
            if (!task.isSuccessful) {
                Log.w(TAG, "Fetching FCM registration token failed", task.exception)
                return@OnCompleteListener
            }
            val token = task.result

            fireBaseFCMApi(token)

        })
    }

    private fun checkNotificationApi() {
        val uid = MySharedPreferences(requireContext()).getToken()

        uid?.let {
            authViewModel.notificationCheckViewModel(NotificationCheckRequest(uid))
        } ?: run {
            // Handle null token, e.g., show error message or redirect user
            showErrorSnackBar("User is not authenticated", false)
        }
    }
    private fun observeNotificationCheckResponse(){
        authViewModel.notificationCheckLiveData.observe(viewLifecycleOwner){

        }
    }






}