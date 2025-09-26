package com.reatailers.Fragments.Auth.register

import android.os.Bundle
import android.util.Patterns
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.reatailers.Base.BaseFragment
import com.reatailers.Model.UserDetailModel
import com.reatailers.databinding.FragmentUserDetailsRegisterBinding


class UserDetailsRegisterFragment : BaseFragment<FragmentUserDetailsRegisterBinding>() {

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserDetailsRegisterBinding = FragmentUserDetailsRegisterBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Set up "Next" button with validation
        binding.btnNxtDetails.setOnClickListener {
            if (validateInputs()) {
                val firstName = binding.etFirstName.text.toString().trim()
                val middleName = binding.etMiddleName.text.toString().trim()
                val lastName = binding.etLastName.text.toString().trim()
                val primaryNumber = binding.etPrimaryNumber.text.toString().trim()
                val secondaryNumber = binding.etSecondaryNumber.text.toString().trim()
                val gender = binding.etGender.text.toString().trim()
                val email = binding.etEmail.text.toString().trim()

                val action = UserDetailsRegisterFragmentDirections.actionUserDetailsRegisterFragmentToUserLocationsRegisterFragment(
                    UserDetailModel(firstName,middleName,lastName,primaryNumber,secondaryNumber,gender,email)
                )
                findNavController().navigate(action)
            }
        }
    }

    private fun validateInputs(): Boolean {
        val firstName = binding.etFirstName.text.toString().trim()
        val middleName = binding.etMiddleName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val primaryNumber = binding.etPrimaryNumber.text.toString().trim()
        val secondaryNumber = binding.etSecondaryNumber.text.toString().trim()
        val gender = binding.etGender.text.toString().trim()
        val email = binding.etEmail.text.toString().trim()

        // Validate first name
        if (firstName.isEmpty()) {
            binding.etFirstName.error = "First name is required"
            return false
        }

        // Validate last name
        if (lastName.isEmpty()) {
            binding.etLastName.error = "Last name is required"
            return false
        }

        // Validate primary phone number
        if (primaryNumber.isEmpty() || !Patterns.PHONE.matcher(primaryNumber).matches()) {
            binding.etPrimaryNumber.error = "Enter a valid primary number"
            return false
        }

        // Validate secondary phone number (optional)
        if (secondaryNumber.isNotEmpty() && !Patterns.PHONE.matcher(secondaryNumber).matches()) {
            binding.etSecondaryNumber.error = "Enter a valid secondary number"
            return false
        }

        // Validate gender
        if (gender.isEmpty()) {
            binding.etGender.error = "Gender is required"
            return false
        }

        // Validate email
        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.error = "Enter a valid email"
            return false
        }

        return true
    }

    private fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }
}