package com.customersiddharth.Fragment

import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Fragment.DialogBox.CityDialogFragment
import com.customersiddharth.Fragment.DialogBox.StateDialogFragment
import com.customersiddharth.MVVM.APIModel.GetEmiState.EmiStateRequest
import com.customersiddharth.MVVM.APIModel.PinCode.PinCodeRequest
import com.customersiddharth.MVVM.APIModel.States.State
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.Model.BankDetail
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentBankDetailsBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.regex.Pattern
import javax.inject.Inject
@AndroidEntryPoint
class BankDetailsFragment : BaseFragment<FragmentBankDetailsBinding>() {
    @Inject
    lateinit var viewModel: AuthViewModel
    private var selectedState: State? = null
    private var stateId: String? = null
    private var cityId: String? = null
    private var pinCodes: List<String> = listOf()
    private lateinit var pickImageLauncher: ActivityResultLauncher<String>
    private var selectedImageUri: Uri? = null
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentBankDetailsBinding = FragmentBankDetailsBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStateSelector()
        setupCitySelector()
        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        // Set up the image picker for the cancel check photo
        pickImageLauncher = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
            uri?.let {
                selectedImageUri = it
                binding.ivCancelCheck.setImageURI(uri)
            }
        }

        binding.ivCancelCheck.setOnClickListener {
            pickImageLauncher.launch("image/*")
        }
        binding.btnNextBank.setOnClickListener{
            if (validateInputs()){
                val bankName = binding.etBankName.text.toString().trim()
                val ifscCode = binding.etIfscCode.text.toString().trim()
                val branchName = binding.etBankBranch.text.toString().trim()
                val accountNumber = binding.etAccountNumber.text.toString().trim()

//                findNavController().navigate(BankDetailsFragmentDirections.actionBankDetailsFragmentToDigitalSignatureFragment(
//                    BankDetails = BankDetail(stateId,cityId,pinCodes.toString(),bankName,ifscCode,branchName,accountNumber)
//                ))
            }
        }

    }
    private fun validateInputs(): Boolean {
        val bankName = binding.etBankName.text.toString().trim()
        val ifscCode = binding.etIfscCode.text.toString().trim()
        val branchName = binding.etBankBranch.text.toString().trim()
        val accountNumber = binding.etAccountNumber.text.toString().trim()
        val pincode = binding.etPincode.text.toString().trim()

        if (pincode.isEmpty()){
            binding.etPincode.error = "Pincode is required"
            return false
        }
        if (stateId.isNullOrEmpty()){
            binding.tvState.error = "State is required"
            return false
        }
        if (cityId.isNullOrEmpty()){
            binding.tvCity.error = "City is required"
            return false
        }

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
        if (selectedImageUri == null) {
            showError("Please upload a cancel check photo")
            return false
        }

        return true
    }

    private fun showError(message: String) {
        // Show an error message to the user (could be a Toast or Snackbar)
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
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
                    viewModel.getPinCode(PinCodeRequest(city.city))
                }).show(parentFragmentManager, "CityDialogBox")
            } ?: showError("Please select a state first.")
        }

        viewModel.getPinCodeLiveData.observe(viewLifecycleOwner) { response ->
            if (response.status == "success") {
                pinCodes = response.pincodes
            } else {
                Log.e("PincodeError", "Failed to fetch pincodes")
                showError("Failed to fetch pincodes. Please try again.")
            }
        }
    }


}