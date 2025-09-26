package com.customersiddharth.Fragment

import android.app.AlertDialog
import android.app.DatePickerDialog
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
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
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.chaos.view.PinView
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.MVVM.APIModel.CustomerDetails.CustomerDetailsReq
import com.customersiddharth.MVVM.APIModel.PrimaryNumberVerify.primaryNumVerifyReq
import com.customersiddharth.MVVM.APIModel.SendOtpEmail.SendOtpEmailReq
import com.customersiddharth.MVVM.APIModel.SendOtpPrimaryNum.SendOtpPrimaryNumReq
import com.customersiddharth.MVVM.APIModel.VerifyMail.VerifyMailReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.Model.UserAllDetails
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentUserDetailsBinding
import com.github.gcacace.signaturepad.views.SignaturePad
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar
import javax.inject.Inject

@AndroidEntryPoint
class UserDetailsFragment : BaseFragment<FragmentUserDetailsBinding>(){
    @Inject
    lateinit var viewModels: AuthViewModel
    val args:UserDetailsFragmentArgs by navArgs()
    private var selectedImageView: View? = null
    private var aadhaarImageUriFront: String? = null
    private var aadhaarImageUriBack: String? = null
    private var panImageUriFront: String? = null
    private var panImageUriBack: String? = null
    private var gstImage:String? = null
    private var isPrimaryOtpVerified = false
    private var isEmailVerify = false
     var gender = "Male"
    var tender_month = "0 month"
    var occupation = "Student"
    private var userProfileImg: String? = null

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserDetailsBinding = FragmentUserDetailsBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        checkBox()

        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }
        setupgenderSpinner()
        //settenderspinner()

        setUpOccupationSpinner()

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
            if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()){
                showErrorSnackBar("Please enter valid email",false)
            }else{
                shwVerifyEmaill()
            }
        }
       /* binding.ciOwnerImage.setOnClickListener {
            checkAndRequestCameraPermission()
        }*/
        binding.apply {
            ivGstFront.setOnClickListener{ selectImage(ivGstFront)}
            ivAadhaarFront.setOnClickListener { selectImage(ivAadhaarFront) }
            ivAadhaarBack.setOnClickListener { selectImage(ivAadhaarBack) }
            ivPanFront.setOnClickListener { selectImage(ivPanFront) }
            ivPanBack.setOnClickListener { selectImage(ivPanBack) }
            ciOwnerImage.setOnClickListener{selectImage(ciOwnerImage)}



            btnNxtDetails.setOnClickListener {
                binding.btnNxtDetails.isClickable = false

                validateInputs()
            }
        }

    }
    private fun checkBox() {

        // Handle checkbox click event
        binding.tvCheckBox.setOnClickListener {
            // Open the URL
            val browserIntent = Intent(
                Intent.ACTION_VIEW,
                Uri.parse("https://splendid-pothos-f0740f.netlify.app/")
            )
            startActivity(browserIntent)
        }
    }


    private fun showVerifyNumberDialog() {

        val number = binding.etPrimaryNumber.text.toString()

//           viewModels.checkPrimaryNoApi(CheckPrimaryNumberRequest(number))
//
//          checkPrimaryApiCall()
        viewModels.sendOtpPrimaryNumFun(SendOtpPrimaryNumReq(number,"customer"))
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

    private fun shwVerifyEmaill(){
        val email = binding.etEmail.text.toString()
        viewModels.sendOtpEmailFun(SendOtpEmailReq(email,"customer"))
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
                            isEmailVerify = true
                            dialog.dismiss()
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
                tender_month = tenderoption[position]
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

    private fun setUpOccupationSpinner(){
        val occupationOption = arrayOf("Student","Teacher","Engineer","Doctor","Lawyer","Business","Freelancer","Homemaker","Other")
        val spinnerAdapter = ArrayAdapter(requireContext(),android.R.layout.simple_spinner_item,occupationOption)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.etOccupation.adapter = spinnerAdapter
        binding.etOccupation.onItemSelectedListener = object : AdapterView.OnItemSelectedListener{
            override fun onItemSelected(
                parent: AdapterView<*>?,
                view: View?,
                position: Int,
                id: Long
            ) {
                occupation = occupationOption[position]
                Log.d("occupatioon",occupation)
            }

            override fun onNothingSelected(parent: AdapterView<*>?) {
                showErrorSnackBar("Please Select Occupation",false)
            }

        }
    }

    private fun validateInputs() {

        val firstName = binding.etFirstName.text.toString().trim()
        val primaryNumber = binding.etPrimaryNumber.text.toString().trim()
        val secondaryNumber = binding.etSecondaryNumber.text.toString().trim()
        val dob = binding.etDob.text.toString().trim()
        val aadhaarNo = binding.etAadhaarNumber.text.toString().trim()
        val panCardNo = binding.etPanNumber.text.toString().trim()
       // val loanamount = binding.etLoanamount.text.toString().trim()
        val middleName = binding.etMiddleName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()
        val monthly_salary = binding.etMonthlySalary.text.toString().trim()
        //val validLoan = MySharedPreferences(requireContext()).getvalidLoan()
        //binding.tvLoanAmount.setText("Under "+validLoan)
        /*if (!isImageSelected()) {
            showErrorSnackBar("Please upload  profile image", false)
            return
        }*/
        if (firstName.isEmpty()){
            binding.etFirstName.error = "Please enter first name"
        return
        }
        if (lastName.isEmpty()){
            binding.etLastName.error = "Please enter last name"
            return
        }
        if (email.isEmpty()){
            binding.etEmail.error = "Please enter email"
            return
        }
        if (isEmailVerify == false){
            binding.etEmail.error = "Email is not Verified"
            return
        }

        if (primaryNumber.isEmpty()) {
            binding.etPrimaryNumber.error = "Please enter primary number"
            return
        }
        if(secondaryNumber.isEmpty()&& !Patterns.PHONE.matcher(secondaryNumber).matches()){

            binding.etSecondaryNumber.error = "Please enter secondary number"
            return
        }
        if (primaryNumber==secondaryNumber){
            binding.etSecondaryNumber.error = "Primary and secondary number cannot be same"
            return
        }
        if (isPrimaryOtpVerified == false){
            binding.etPrimaryNumber.error="Primary Number is not verified"
            return
        }
        if (dob.isEmpty()) {
            binding.etDob.error = "Please enter date of birth"
            return
        }
        if (monthly_salary.isEmpty()){
            binding.etMonthlySalary.error = "Please enter monthly salary"
            return
        }
//        if (loanamount.isEmpty()){
//            binding.etLoanamount.error = "Please enter loan amount"
//            return
//        }
//        if (validLoan != null) {
//            if (loanamount.isNotEmpty() && validLoan.isNotEmpty()) {
//                val loanAmountValue = loanamount.toDoubleOrNull()
//                val validLoanValue = validLoan.toDoubleOrNull()
//
//                if (loanAmountValue != null && validLoanValue != null && loanAmountValue > validLoanValue) {
//                    binding.etLoanamount.error = "Please enter a valid loan amount"
//                    return
//                }
//
//            }
//        }

        if (aadhaarNo.isEmpty()) {
            binding.etAadhaarNumber.error = "Please enter Aadhaar number"
            return
        }

        if (aadhaarImageUriFront.isNullOrEmpty() && aadhaarImageUriBack.isNullOrEmpty()) {
            showErrorSnackBar("Please capture both Aadhaar images.",false)
            return
        }
         if (!isValidAadhaarNumber(aadhaarNo)) {
            binding.etAadhaarNumber.error = "Invalid Aadhaar number format"
             return
        }
        if (!binding.checkboxTerms.isChecked()){
            showErrorSnackBar("Please agree to the terms and conditions.",false)
            return
        }
        else {
           // navigateToNextScreen()
//            findNavController().navigate(UserDetailsFragmentDirections.actionUserDetailsFragmentToBankDetailsFragment(userAllDetail = UserAllDetails(
//                firstName,middleName,lastName,primaryNumber,secondaryNumber,gender,email,dob,userProfileImg.toString(),aadhaarNo,aadhaarImageUriFront.toString(),aadhaarImageUriBack.toString(),panCardNo,
//                panImageUriFront.toString(),panImageUriBack.toString(),
//                monthly_salary,occupation,loanamount,args.productId,tender_month)))
            viewModels.customerDetailsFun(CustomerDetailsReq(aadhaarImageUriBack.toString(),aadhaarImageUriFront.toString(),args.customerId,dob,email,firstName,
                gender,lastName,middleName,monthly_salary,occupation,panImageUriBack.toString(),panImageUriFront.toString(),panCardNo,primaryNumber,secondaryNumber))

             viewModels.customerDetailsLiveData.observe(viewLifecycleOwner){
                 try {
                     loader.show()
                     if (it.status == "success"){
                         loader.dismiss()
                         showErrorSnackBar(it.msg,false)
                         val action = UserDetailsFragmentDirections.actionUserDetailsFragmentToEmiDetailsFragment(args.productId,args.customerId)
                         findNavController().navigate(action)
                     }
                 }catch (e:Exception){

                 }
             }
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
            userProfileImg = getStringImage(it)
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
            binding.ivAadhaarFront -> aadhaarImageUriFront = imageString ?: ""
            binding.ivAadhaarBack -> aadhaarImageUriBack = imageString ?: ""
            binding.ivPanFront -> panImageUriFront = imageString ?: ""
            binding.ivPanBack -> panImageUriBack = imageString ?: ""
            binding.ivGstFront -> gstImage = imageString ?: ""
        }
    }

}