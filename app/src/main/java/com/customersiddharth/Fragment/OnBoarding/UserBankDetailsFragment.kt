package com.customersiddharth.Fragment.OnBoarding

import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.util.Base64
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.MVVM.APIModel.AddRetailer.AddRetailerRequest
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.databinding.FragmentUserBankDetailsBinding
import dagger.hilt.android.AndroidEntryPoint
import java.io.ByteArrayOutputStream
import java.io.InputStream
import java.util.regex.Pattern
import javax.inject.Inject


@AndroidEntryPoint
class UserBankDetailsFragment : BaseFragment<FragmentUserBankDetailsBinding>(){
    @Inject
    lateinit var viewModel: AuthViewModel
    val args: UserBankDetailsFragmentArgs by navArgs()
    private lateinit var pickImageLauncher: ActivityResultLauncher<String>
    private var selectedImageUri: Uri? = null
    private var base64CancelCheck: String? = null
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserBankDetailsBinding = FragmentUserBankDetailsBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        checkBox()
        // Set up the image picker for the cancel check photo
        pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                selectedImageUri = it
                binding.ivCancelCheck.setImageURI(uri)
                convertImageToBase64(uri) // Convert to Base64
            }
        }

        binding.ivCancelCheck.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }
        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        // Set up the "Next" button with validation
        binding.btnNextBank.setOnClickListener {
            if (validateInputs()) {
                val bankName = binding.etBankName.text.toString().trim()
                val ifscCode = binding.etIfscCode.text.toString().trim()
                val branchName = binding.etBankBranch.text.toString().trim()
                val accountNumber = binding.etAccountNumber.text.toString().trim()
                loader.show()
                viewModel.registerRetailerFun(AddRetailerRequest(
                    aadhaar_back = args.userLocations.userDetailModel.aadhaarImageUriBack,
                    aadhaar_front = args.userLocations.userDetailModel.aadhaarImageUriFront,
                    aadhaar_number = args.userLocations.userDetailModel.aadhaarNo,
                    account_number = accountNumber,
                    bank_name = bankName,
                    branch_name = branchName,
                    cancel_check = base64CancelCheck ?: "",
                    city = args.userLocations.city.toString(),
                    email_id = args.userLocations.userDetailModel.email,
                    first_name = args.userLocations.userDetailModel.firstName,
                    gender = args.userLocations.userDetailModel.gender,
                    gst_number = args.userLocations.userDetailModel.gstNo,
                    gst_photo = args.userLocations.userDetailModel.gstImage,
                    ifsc_code = ifscCode,
                    last_name = args.userLocations.userDetailModel.lastName,
                    lats = args.userLocations.userDetailModel.latitude.toString(),
                    longs = args.userLocations.userDetailModel.longitude.toString(),
                    mid_name = args.userLocations.userDetailModel.middleName,
                    owner_photo = args.userLocations.userDetailModel.userProfileImg.toString(),
                    pan_number = args.userLocations.userDetailModel.panCardNo.toString(),
                    pincode = args.userLocations.pinCode,
                    primary_number = args.userLocations.userDetailModel.primaryNumber,
                    second_number = args.userLocations.userDetailModel.secondaryNumber,
                    shop_photo = args.userLocations.userDetailModel.shopImage.toString(),
                    state = args.userLocations.state.toString(),
                    pan_back = args.userLocations.userDetailModel.panImageUriBack.toString(),
                    pan_front = args.userLocations.userDetailModel.panImageUriFront.toString()
                ))
                viewModel.registerRetailerLiveData.observe(viewLifecycleOwner){
                    try {

                        showErrorSnackBar(it.msg,false)
                        if (it.status.equals("success")){
                            loader.dismiss()
                            findNavController().navigate(UserBankDetailsFragmentDirections.actionUserBankDetailsFragmentToLoginFragment())
                        }
                    }catch (e:Exception){


                    }

                }

            }
        }
    }

    private fun validateInputs(): Boolean {
        val bankName = binding.etBankName.text.toString().trim()
        val ifscCode = binding.etIfscCode.text.toString().trim()
        val branchName = binding.etBankBranch.text.toString().trim()
        val accountNumber = binding.etAccountNumber.text.toString().trim()

        // Bank Name validation
        if (bankName.isEmpty()) {
            binding.etBankName.error = "Bank name is required"
            return false
        }

        // IFSC Code validation
        if (!Pattern.matches("^[A-Z]{4}0[A-Z0-9]{6}$", ifscCode)) {
            binding.etIfscCode.error = "Invalid IFSC Code"
            return false
        }

        // Branch Name validation
        if (branchName.isEmpty()) {
            binding.etBankBranch.error = "Branch name is required"
            return false
        }

        // Account Number validation
        if (accountNumber.isEmpty() || accountNumber.length < 9) {
            binding.etAccountNumber.error = "Invalid account number"
            return false
        }

        // Check if cancel check photo is selected
        if (base64CancelCheck == null) {
            showError("Please upload a cancel check photo")
            return false
        }

        if (!binding.checkboxTerms.isChecked()){
            showErrorSnackBar("Please agree to the terms and conditions.",false)
            return false
        }

        return true
    }

    private fun showError(message: String) {
        // Show an error message to the user (could be a Toast or Snackbar)
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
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
    private fun convertImageToBase64(uri: Uri) {
        try {
            val inputStream: InputStream? = requireContext().contentResolver.openInputStream(uri)
            val bitmap = BitmapFactory.decodeStream(inputStream)
            val outputStream = ByteArrayOutputStream()
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, outputStream)
            val byteArray = outputStream.toByteArray()
            base64CancelCheck = Base64.encodeToString(byteArray, Base64.DEFAULT)
        } catch (e: Exception) {
            showError("Error converting image to Base64")
        }
    }
    }




