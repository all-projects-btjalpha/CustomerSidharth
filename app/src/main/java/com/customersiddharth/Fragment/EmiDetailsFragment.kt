package com.customersiddharth.Fragment

import android.content.Intent
import android.content.pm.ActivityInfo
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.CustomCaptureActivity
import com.customersiddharth.Fragment.DialogBox.CityDialogFragment
import com.customersiddharth.Fragment.DialogBox.StateDialogFragment
import com.customersiddharth.MVVM.APIModel.PinCode.PinCodeRequest
import com.customersiddharth.MVVM.APIModel.States.State
import com.customersiddharth.MVVM.APIModel.TenureLoanLimit.RetailerLimitReq
import com.customersiddharth.MVVM.APIModel.TenureLoanLimit.RetailerLimitRes
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.Model.EmiDetails
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentEmiDetailsBinding
import com.journeyapps.barcodescanner.ScanContract
import com.journeyapps.barcodescanner.ScanOptions
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class EmiDetailsFragment : BaseFragment<FragmentEmiDetailsBinding>() {
    @Inject
    lateinit var viewModel: AuthViewModel
    val args: EmiDetailsFragmentArgs by navArgs()
    private var validLoan:String? = null
    private var tenure_month:List<String> = listOf()
    private var selectedImageView: View? = null
    private var userProfileImage: String? = null
    private var selectedState: State? = null
    private var stateId: String? = null
    private var cityId: String? = null
    private var pinCodes: List<String> = listOf()
    var tender_month = "1 month"
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentEmiDetailsBinding = FragmentEmiDetailsBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loanAmountTextWatcher()
        setupStateSelector()
        setupCitySelector()
        barcodeScanner()
        loanLimit()

        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.tvAddititionalPay.setOnClickListener {
            binding.tlAdditionalPay.visibility = View.VISIBLE
        }

        binding.apply {

            ciOwnerImage.setOnClickListener { selectImage(ciOwnerImage) }
        }
        binding.btnNxtDetails.setOnClickListener {
            if (validateInputs()) {
                val imeiNumber = binding.etImei.text.toString().trim()
                val downPayment = binding.etDownPayment.text.toString().trim()
                val additionalPay = binding.etAdditionalPay.text.toString().trim()
                val loanAmount = binding.etLoanamount.text.toString().trim()
                val imeiNumberS = binding.etImeiSecond.text.toString().trim()

                findNavController().navigate(EmiDetailsFragmentDirections.actionEmiDetailsFragmentToDigitalSignatureFragment(
                    EmiDetails(args.productId,stateId,cityId,imeiNumber,tender_month,downPayment,additionalPay,loanAmount,userProfileImage.toString(),args.customerId,imeiNumberS)
                ))
            }
        }
    }

    private fun setTenderSpinner() {
        if (tenure_month.isNotEmpty()) {
            val spinnerAdapter = ArrayAdapter(
                requireContext(),
                android.R.layout.simple_spinner_item,
                tenure_month
            )
            spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            binding.etTender.adapter = spinnerAdapter

            binding.etTender.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
                override fun onItemSelected(
                    parent: AdapterView<*>,
                    view: View?,
                    position: Int,
                    id: Long
                ) {
                    tender_month = tenure_month[position]
                }

                override fun onNothingSelected(parent: AdapterView<*>) {
                    showErrorSnackBar("Please select a tender type", false)
                }
            }
        } else {
            showErrorSnackBar("No tenure options available", false)
        }
    }


    private fun setupStateSelector() {
        binding.llState.setOnClickListener {
            StateDialogFragment(onItemSelected = { state ->
                state?.let {
                    selectedState = it
                    binding.tvState.text = it.name
                    stateId = it.id

                    //getEmiState
                    //viewModel.getEmiStateFun(EmiStateRequest(state_id = it.id))

                }
            }).show(parentFragmentManager, "StateDialogBox")
        }
    }

    private fun setupCitySelector() {
        binding.llCity.setOnClickListener {
            selectedState?.let {
                CityDialogFragment(it, onCitySelected = { city ->
                    binding.tvCity.text = city.city
                    cityId = city.id

                }).show(parentFragmentManager, "CityDialogBox")
            } ?: showError("Please select a state first.")
        }

    }

    private fun showError(message: String) {
        // Show an error message to the user (could be a Toast or Snackbar)
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    private fun selectImage(imageView: View) {
        selectedImageView = imageView
        checkAndRequestCameraPermission()
    }

    private fun checkAndRequestCameraPermission() {
        when {
            ContextCompat.checkSelfPermission(
                requireContext(),
                android.Manifest.permission.CAMERA
            ) == PackageManager.PERMISSION_GRANTED -> openCamera()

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

            binding.ciOwnerImage -> userProfileImage = imageString ?: ""
        }
    }
    private fun loanLimit(){
        val retailerId = MySharedPreferences(requireContext()).getRetailerId()
        viewModel.retailerLimitFun(RetailerLimitReq(retailerId.toString()))
        viewModel.retailerLimitLiveData.observe(viewLifecycleOwner){
            try {
                if (it.status == "success"){
                    showErrorSnackBar(it.msg,false)
                    validLoan = it.loan_limit
                    tenure_month = it.tenure
                    if (tenure_month.isNotEmpty()) {
                        setTenderSpinner()
                    } else {
                        showErrorSnackBar("No tenure options available", false)
                    }
                }
            }catch (e:Exception){

            }
        }
    }

    private fun validateInputs(): Boolean {
        val imeiNumber = binding.etImei.text.toString().trim()
        val imeiNumberS = binding.etImeiSecond.text.toString().trim()
        val downPayment = binding.etDownPayment.text.toString().trim()
        val additionalPay = binding.etAdditionalPay.text.toString().trim().toDoubleOrNull()
        val loanAmount = binding.etLoanamount.text.toString().trim()
       // val validLoan = MySharedPreferences(requireContext()).getvalidLoan()

        if (userProfileImage.isNullOrEmpty()) {
            showErrorSnackBar("Please upload customer profile image", false)
            return false
        }

        if (stateId.isNullOrEmpty()) {
            showErrorSnackBar("Please select a state", false)
            return false
        }

        if (cityId.isNullOrEmpty()) {
            showErrorSnackBar("Please select a city", false)
            return false
        }

        if (imeiNumber.isEmpty()) {
            showErrorSnackBar("Please enter IMEI number", false)
            return false
        }
        if (imeiNumber.length != 15) {
            showErrorSnackBar("Please enter a valid IMEI number", false)
            return false
        }
        if (imeiNumberS.isEmpty()){
            showErrorSnackBar("Please enter IMEI number", false)
            return false
        }
        if (imeiNumberS.length != 15) {
            showErrorSnackBar("Please enter a valid IMEI number", false)
            return false
        }
        if (tender_month.isEmpty()) {
            showErrorSnackBar("Please select a tender type", false)
            return false
        }

        if (loanAmount.isEmpty()) {
            showErrorSnackBar("Please enter loan amount", false)
            return false
        }

        val loanAmountValue = loanAmount.toDoubleOrNull()
        if (loanAmountValue == null) {
            showErrorSnackBar("Please enter a valid loan amount", false)
            return false
        }
        if (validLoan != null && validLoan!!.isNotEmpty()) {
            val validLoanValue = validLoan!!.toDoubleOrNull()
            if (validLoanValue != null && loanAmountValue > validLoanValue) {
                showErrorSnackBar("Please enter a valid loan amount", false)
                return false
            }
        }

        if (downPayment.isEmpty()) {
            showErrorSnackBar("Please enter down payment", false)
            return false
        }

        val downPaymentValue = downPayment.toDoubleOrNull()
        if (downPaymentValue == null) {
            showErrorSnackBar("Please enter a valid down payment", false)
            return false
        }

        if (downPaymentValue < loanAmountValue * 0.3) {
            showErrorSnackBar("Down payment must be at least 30% of the loan amount", false)
            return false
        }
        if (downPaymentValue > loanAmountValue * 0.3) {
            showErrorSnackBar("Down payment 30% of the loan amount", false)
            return false
        }

//        val additionalPayValue = additionalPay.toDoubleOrNull()
//        if (additionalPayValue == null) {
//            showErrorSnackBar("Please enter a valid additional pay", false)
//            return false
//        }
//
        if (additionalPay != null) {
            if (additionalPay > loanAmountValue - downPaymentValue) {
                showErrorSnackBar("Additional pay must be less, Loan Amount - Down Payment", false)
                return false
            }
        }

        return true
    }
    private fun loanAmountTextWatcher(){
        binding.etLoanamount.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                val loanAmountText = s.toString()
                if (loanAmountText.isNotEmpty()) {
                    val loanAmountValue = loanAmountText.toDoubleOrNull()
                    if (loanAmountValue != null) {
                        val downPaymentValue = loanAmountValue * 0.3
                        binding.etDownPayment.setText(downPaymentValue.toString())
                    } else {
                        binding.etDownPayment.setText("")
                    }
                } else {
                    binding.etDownPayment.setText("")
                }
            }

            override fun afterTextChanged(s: Editable?) {}
        })

    }
    private fun barcodeScanner() {
        binding.qrCodeScanner.setOnClickListener {
            val options = ScanOptions().apply {
                setPrompt("Scan a QR Code or Barcode") // Message for the scanner
                setBeepEnabled(true) // Enable beep sound after scanning
                setOrientationLocked(false) // Lock screen orientation
                // Optionally set custom capture activity
                // setCaptureActivity(CustomCaptureActivity::class.java)
            }
            barcodeLauncher.launch(options) // Launch the scanner
        }
    }


    // Handle the result of the barcode scan
    private val barcodeLauncher = registerForActivityResult(ScanContract()) { result ->
        if (result.contents != null) {
            val scannedUrl = result.contents
            Toast.makeText(requireContext(), "Scanned: $scannedUrl", Toast.LENGTH_LONG).show()

            // Check if the scanned content is a URL
            if (scannedUrl.startsWith("http://") || scannedUrl.startsWith("https://")) {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse(scannedUrl))
                startActivity(intent) // Open the URL in a browser
            } else {
                Toast.makeText(requireContext(), "Scanned content is not a valid URL", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(requireContext(), "Scan cancelled", Toast.LENGTH_SHORT).show()
        }
    }




}

