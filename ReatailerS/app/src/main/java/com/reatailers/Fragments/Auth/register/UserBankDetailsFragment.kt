package com.reatailers.Fragments.Auth.register

import android.net.Uri
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.navigation.fragment.findNavController
import com.reatailers.Base.BaseFragment
import com.reatailers.R
import com.reatailers.databinding.FragmentUserBankDetailsBinding
import java.util.regex.Pattern


class UserBankDetailsFragment : BaseFragment<FragmentUserBankDetailsBinding>() {

    private lateinit var pickImageLauncher: ActivityResultLauncher<String>
    private var selectedImageUri: Uri? = null

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserBankDetailsBinding = FragmentUserBankDetailsBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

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

        // Set up the "Next" button with validation
        binding.btnNextBank.setOnClickListener {
            if (validateInputs()) {
//                // Navigate to the next fragment if all inputs are valid
//                val action = UserB.actionUserBankDetailsFragmentToNextFragment()
//                findNavController().navigate(action)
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
}