package com.customersiddharth.Fragment.OnBoarding

import android.Manifest
import android.app.AlertDialog
import android.app.DatePickerDialog
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.location.Location
import android.location.LocationManager
import android.os.Bundle
import android.os.Looper
import android.provider.Settings
import android.util.Log
import android.util.Patterns
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import com.bumptech.glide.Glide
import com.chaos.view.PinView
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Fragment.DialogBox.EmailOtpDialogFragment
import com.customersiddharth.Fragment.OnBoarding.UserDetailsRegisterFragmentDirections
import com.customersiddharth.Fragment.OnBoarding.UserLocationRegisterFragmentDirections
import com.customersiddharth.MVVM.APIModel.PrimaryNumberVerify.primaryNumVerifyReq
import com.customersiddharth.MVVM.APIModel.SendOtpEmail.SendOtpEmailReq
import com.customersiddharth.MVVM.APIModel.SendOtpPrimaryNum.SendOtpPrimaryNumReq
import com.customersiddharth.MVVM.APIModel.VerifyMail.VerifyMailReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.Model.UserDetailModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentUserDetailsRegisterBinding
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationCallback
import com.google.android.gms.location.LocationRequest
import com.google.android.gms.location.LocationResult
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar
import javax.inject.Inject

@AndroidEntryPoint
class UserDetailsRegisterFragment : BaseFragment<FragmentUserDetailsRegisterBinding>() {
    @Inject
    lateinit var viewModels:AuthViewModel
    private lateinit var fusedLocationClient: FusedLocationProviderClient
    private var latitude: Double? = null
    private var longitude: Double? = null
    private var  shopImage:String? = null
    private var selectedImageView: View? = null
    private var aadhaarImageUriFront: String? = null
    private var aadhaarImageUriBack: String? = null
    private var panImageUriFront: String? = null
    private var panImageUriBack: String? = null
    private var gstImage:String? = null
    var gender = "Male"
    private var isEmilOtpVerified = false
    private var isPrimaryOtpVerified = false
    private var userProfileImg: String? = null
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserDetailsRegisterBinding = FragmentUserDetailsRegisterBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        // Initialize FusedLocationProviderClient
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(requireActivity())

        // Request Location Permission
        requestLocationPermission()

        setupgenderSpinner()
        settenderspinner()
        binding.etDob.setOnClickListener {
            showDatePicker()

        }

        binding.tvVerifynumber.setOnClickListener {
          val primaryNumber =  binding.etPrimaryNumber.text.toString()
            if (primaryNumber.isEmpty() || primaryNumber.length!=10){
               showErrorSnackBar("Please enter valid primary number",false)
            }else {
                showVerifyNumberDialog()
            }
        }

        binding.tvVerifyEmail.setOnClickListener {
            val email = binding.etEmail.text.toString()
            if (email.isEmpty()|| !Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                showErrorSnackBar("Please enter valid email",false)
            }else{
                shwVerifyEmaill()
            }
        }
        /* binding.ciOwnerImage.setOnClickListener {
             checkAndRequestCameraPermission()
         }*/
        binding.apply {
            ivGstFront.setOnClickListener{ selectImage(ivGstFront) }
            ivAadhaarFront.setOnClickListener { selectImage(ivAadhaarFront) }
            ivAadhaarBack.setOnClickListener { selectImage(ivAadhaarBack) }
            ivPanFront.setOnClickListener { selectImage(ivPanFront) }
            ivPanBack.setOnClickListener { selectImage(ivPanBack) }
            ivShopPhoto.setOnClickListener { selectImage(ivShopPhoto) }
            ciOwnerImage.setOnClickListener{selectImage(ciOwnerImage)}



            btnNxtDetails.setOnClickListener {
                validateInputs()
            }
        }

    }

    private fun showVerifyNumberDialog() {

          val number = binding.etPrimaryNumber.text.toString()

//           viewModels.checkPrimaryNoApi(CheckPrimaryNumberRequest(number))
//
//          checkPrimaryApiCall()
        viewModels.sendOtpPrimaryNumFun(SendOtpPrimaryNumReq(number,"retailer"))
        viewModels.sendOtpPrimaryNumLiveData.observe(viewLifecycleOwner) {
            try {
                showErrorSnackBar(it.msg.toString(), true)
                if (it.status == "success") {

                }
            } catch (e: Exception) {
            }
        }

        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialogotpscreen, null)
        val builder = AlertDialog.Builder(requireContext())
        builder.setView(dialogView)
        val dialog = builder.create()
        dialog.show()
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )

        val pinView = dialogView.findViewById<PinView>(R.id.firstPinView)
        val btnSubmit = dialogView.findViewById<TextView>(R.id.tvLetSubmit)

        btnSubmit.setOnClickListener {
            val numbers = binding.etPrimaryNumber.text.toString()
            val otp = pinView.text.toString().trim()

            //  viewModels.verifyPrimaryNumberApi(VerifyOtpPrimaryRequest(otp.toString(),numbers))
            //  viewModels.verifyPrimaryNumberApiLiveData.observe(viewLifecycleOwner){
//            if (otp == "123456") {
//                //  val message = it.msg
//                //   Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()// Verify if entered OTP matches the expected OTP
//                // Toast.makeText(requireContext(), "OTP Verified Successfully", Toast.LENGTH_SHORT).show()
//                // isOtpVerified = true // Set OTP verification flag to true
//                dialog.dismiss()
//            }
//            else {
//                Toast.makeText(requireContext(), "Invalid OTP, please try again", Toast.LENGTH_SHORT).show()
//            }
            viewModels.primaryNumVerifyFun(primaryNumVerifyReq(otp,numbers))
            viewModels.primaryNumVerifyLiveData.observe(viewLifecycleOwner){
                try {
                    if (otp == "123456") {
                        if (it.status == "success") {
                            showErrorSnackBar(it.msg.toString(), true)
                            isPrimaryOtpVerified = true
                            dialog.dismiss()
                        }
                    }
                    else{
                        showErrorSnackBar("Invalid OTP, please try again",false)

                    }
                }catch (e:Exception){

                }
            }
        }
    }


    private fun showDatePicker() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(requireContext(), { _, selectedYear, selectedMonth, selectedDay ->
            val formattedDate = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear)
            binding.etDob.setText(formattedDate)
        }, year, month, day)

        datePickerDialog.show()
    }

    private fun settenderspinner() {
        val tenderoption = arrayOf("0 month","1 month", "2 month", "3 month", "4 month", "5 month","6 month","7 month","8 month","9 month","10 month","11 month","12 month","1 year","2 year","3 year")
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, tenderoption)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.etTender.adapter = spinnerAdapter

        binding.etTender.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                gender = tenderoption[position]
                Log.d("search", gender)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                showErrorSnackBar("Please Select Tender Type", false)
            }
        }       }

    private fun setupgenderSpinner() {
        val bhkOptions = arrayOf("Male", "Female", "Other")
        val spinnerAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_item, bhkOptions)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.etGender.adapter = spinnerAdapter

        binding.etGender.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>, view: View?, position: Int, id: Long) {
                gender = bhkOptions[position]
                Log.d("search", gender)
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                showErrorSnackBar("Please Select Bhk Type", false)
            }
        }    }



    private fun validateInputs() {

        val firstName = binding.etFirstName.text.toString().trim()
        val primaryNumber = binding.etPrimaryNumber.text.toString().trim()
        val secondaryNumber = binding.etSecondaryNumber.text.toString().trim()
        val dob = binding.etDob.text.toString().trim()
        val aadhaarNo = binding.etAadhaarNumber.text.toString().trim()
        val panCardNo = binding.etPanNumber.text.toString().trim()
        val middleName = binding.etMiddleName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val gstNo = binding.etGstNumber.text.toString()

        if (!isImageSelected()) {
            showErrorSnackBar("Please upload  profile image", false)
            return
        }
        if (firstName.isEmpty()){
            binding.etFirstName.error = "Please enter first name"
            showErrorSnackBar("Please enter first name",false)
            return
        }
        if (lastName.isEmpty()){
            binding.etLastName.error = "Please enter last name"
            showErrorSnackBar("Please enter last name",false)
            return
        }
        if (email.isEmpty()){
            binding.etEmail.error = "Please enter email"
            showErrorSnackBar("Please enter email",false)
            return
        }
        if (isEmilOtpVerified == false){
            binding.etEmail.error = "Email is not Verified"
            showErrorSnackBar("Email is not Verified",false)
            return
        }
        if (primaryNumber.isEmpty()) {
            binding.etPrimaryNumber.error = "Please enter primary number"
            showErrorSnackBar("Please enter primary number",false)
            return
        }
        if(secondaryNumber.isEmpty()&& !Patterns.PHONE.matcher(secondaryNumber).matches()){

            binding.etSecondaryNumber.error = "Please enter secondary number"
            showErrorSnackBar("Please enter secondary number",false)
            return
        }
        if (primaryNumber == secondaryNumber){
            binding.etSecondaryNumber.error = "Primary and secondary number cannot be same"
            showErrorSnackBar("Primary and secondary number cannot be same",false)
            return
        }
        if (isPrimaryOtpVerified == false){
            binding.etPrimaryNumber.error = "Primary Number is not Verified"
            showErrorSnackBar("Primary Number is not Verified",false)
            return
        }
        if (dob.isEmpty()) {
            binding.etDob.error = "Please enter date of birth"
            showErrorSnackBar("Please enter date of birth",false)
            return
        }

        if (aadhaarNo.isEmpty()) {
            binding.etAadhaarNumber.error = "Please enter Aadhaar number"
            showErrorSnackBar("Please enter Aadhaar number",false)
            return
        }

        if (aadhaarImageUriFront.isNullOrEmpty() && aadhaarImageUriBack.isNullOrEmpty()) {
            showErrorSnackBar("Please capture both Aadhaar images.",false)
            return
        }
        if (panImageUriFront.isNullOrEmpty() && panImageUriBack.isNullOrEmpty()) {
            showErrorSnackBar("Please capture both PAN images.",false)
            return
        }

        if (gstImage.isNullOrEmpty()){
            showErrorSnackBar("please Capture Gst Image",false)
            return
        }
        if(shopImage.isNullOrEmpty()){
            showErrorSnackBar("please Capture Shop Image",false)
            return
        }

        if(!isValidGSTNo(gstNo)){
            binding.etGstNumber.error = "Invalid GST number format"
            showErrorSnackBar("Invalid GST number format",false)
            return
        }else{
            Toast.makeText(requireContext(),"valid GST number format", Toast.LENGTH_LONG).show()
        }

        if (!isValidAadhaarNumber(aadhaarNo)) {
            binding.etAadhaarNumber.error = "Invalid Aadhaar number format"
            showErrorSnackBar("Invalid Aadhaar number format",false)
            return
        }else if (!isValidPanCardNo(panCardNo)) {
            binding.etPanNumber.error = "Invalid Pan Card number format"
            showErrorSnackBar("Invalid Pan Card number format",false)
        }
        else {
            // navigateToNextScreen()
            val action = UserDetailsRegisterFragmentDirections.actionUserDetailsRegisterFragmentToUserLocationRegisterFragment(
                UserDetailModel(firstName,middleName,lastName,primaryNumber,secondaryNumber,gender,
                    email,dob,userProfileImg.toString(),aadhaarNo,aadhaarImageUriFront.toString(),
                    aadhaarImageUriBack.toString(),panCardNo,panImageUriFront.toString(),panImageUriBack.toString(),
                    gstImage.toString(),gstNo,latitude.toString(),longitude.toString(),shopImage.toString())
            )
            findNavController().navigate(action)
        }


    }

    private fun isImageSelected(): Boolean {
        return userProfileImg != null

    }

    private fun isValidAadhaarNumber(str: String?): Boolean {
        val regex = "^[2-9]{1}[0-9]{3}[0-9]{4}[0-9]{4}$".toRegex()
        return !str.isNullOrEmpty() && regex.matches(str)
    }
    private fun isValidPanCardNo(panCardNo: String?): Boolean {
        val regex = "[A-Z]{5}[0-9]{4}[A-Z]".toRegex()
        return !panCardNo.isNullOrEmpty() && regex.matches(panCardNo)
    }
    private fun selectImage(imageView: View) {
        selectedImageView = imageView
        checkAndRequestCameraPermission()
    }

    private fun checkAndRequestCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(requireContext(), android.Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED -> openCamera()
            else -> permissionCameraLauncher.launch(android.Manifest.permission.CAMERA)
        }
    }

    private val permissionCameraLauncher = registerForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) openCamera()
        else Toast.makeText(requireContext(), "Camera permission denied", Toast.LENGTH_SHORT).show()
    }

    private fun openCamera() {
        takePictureLauncher.launch(null)
    }


    private val takePictureLauncher = registerForActivityResult(
        ActivityResultContracts.TakePicturePreview()
    ) { bitmap ->
        bitmap?.let {
            setProfileImage(it)
            setImageUri(getStringImage(it))
            //userProfileImg = getStringImage(it)
        }
    }

    private fun setProfileImage(bitmap: Bitmap) {
        selectedImageView?.let { imageView ->
            Glide.with(requireContext())
                .load(bitmap)
                .placeholder(R.drawable.userr) // Placeholder image if needed
                .into(imageView as ImageView)
        }
    }

    private fun setImageUri(imageString: String?) {
        when (selectedImageView) {
            binding.ciOwnerImage -> userProfileImg = imageString ?: ""
            binding.ivShopPhoto-> shopImage = imageString ?: ""
            binding.ivAadhaarFront -> aadhaarImageUriFront = imageString ?: ""
            binding.ivAadhaarBack -> aadhaarImageUriBack = imageString ?: ""
            binding.ivPanFront -> panImageUriFront = imageString ?: ""
            binding.ivPanBack -> panImageUriBack = imageString ?: ""
            binding.ivGstFront -> gstImage = imageString ?: ""

        }
    }
    fun isValidGSTNo(str: String?): Boolean {
        // Regex to check valid GST (Goods and Services Tax) number
        val regex = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}Z[0-9A-Z]{1}$".toRegex()

        // If the string is null, return false
        if (str.isNullOrEmpty()) {
            return false
        }

        // Return if the string matched the regex
        return regex.matches(str)
    }

    private fun shwVerifyEmaill(){
        val email = binding.etEmail.text.toString()
        viewModels.sendOtpEmailFun(SendOtpEmailReq(email,"retailer"))
        viewModels.sendOtpEmailLiveData.observe(viewLifecycleOwner) {
            try {
                showErrorSnackBar(it.msg.toString(), true)
                if (it.status == "success") {

                }
            } catch (e: Exception) {
            }
        }

        val dialogView = LayoutInflater.from(requireContext()).inflate(R.layout.dialogotpscreen, null)
        val builder = AlertDialog.Builder(requireContext())
        builder.setView(dialogView)
        val dialog = builder.create()
        dialog.show()
        dialog.window?.setLayout(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )


        val pinView = dialogView.findViewById<PinView>(R.id.firstPinView)
        val btnSubmit = dialogView.findViewById<TextView>(R.id.tvLetSubmit)

        btnSubmit.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val otp = pinView.text.toString().trim()

            viewModels.verifyMailFun(VerifyMailReq(email,otp))
            viewModels.verifyMailLiveData.observe(viewLifecycleOwner){
                try {
                    showErrorSnackBar(it.msg.toString(), true)
                    if (it.status == "success") {
                        isEmilOtpVerified = true
                        dialog.dismiss()
                    }

                }catch (e:Exception){

                }
            }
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
            // Always request permission when app opens
            locationPermissionLauncher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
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
    private fun fetchUpdatedLocation() {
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
