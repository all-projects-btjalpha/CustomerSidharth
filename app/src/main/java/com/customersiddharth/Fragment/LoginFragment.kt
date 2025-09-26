package com.customersiddharth.Fragment

import android.os.Bundle
import android.text.InputType
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.fragment.findNavController
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.MVVM.APIModel.login.RetailerLoginRequest
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentLoginBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class LoginFragment : BaseFragment<FragmentLoginBinding>() {

    @Inject
    lateinit var authViewModel: AuthViewModel

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentLoginBinding = FragmentLoginBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        eyeButton()

        binding.tvRetailer.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_userDetailsRegisterFragment)
        }

        // Set onClickListener for the login button
        binding.logInButton.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()

            // Validate email and password
            if (validateInput(email, password)) {
                // Call your login function here
            } else{
                authViewModel.retailerLoginApi(RetailerLoginRequest(dealer_id = email,password=password))
                authViewModel.retailerLoginApiLiveData.observe(viewLifecycleOwner){

                    try {
                        if (it.status.equals("success")) {
                            val retailerId = it.retailer_id
                            val retailerPrefs = MySharedPreferences(requireContext())
                            retailerPrefs.retailerid(retailerId)
                            val prefs = MySharedPreferences(requireContext())
                            prefs.setLoginStatus(true)
                            val message = it.msg
                            Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
                            findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
                        }

                    }catch (excaption:IllegalArgumentException){
                        //







                    }

                }
            }
        }
    }

    private fun validateInput(email: String, password: String): Boolean {
        return when {
            email.isEmpty() -> {
                showToast("Please enter your email.")
                false
            }

            password.isEmpty() -> {
                showToast("Please enter your password.")
                false
            }
            else -> true
        }
    }
/*
    private fun loginUser(email: String, password: String) {
        Toast.makeText(requireContext(), "Login successful for $email", Toast.LENGTH_SHORT).show()
        findNavController().navigate(R.id.action_loginFragment_to_homeFragment)
    }*/

    private fun showToast(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }
    private fun eyeButton() {
        // Access the EditText directly
        val passwordEditText = binding.etPassword

        binding.ivEye.setOnClickListener {
            // Toggle password visibility
            if (passwordEditText.inputType == InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD) {
                // Show the password
                passwordEditText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                binding.ivEye.setImageResource(R.drawable.eye_on) // Replace with your visible eye icon
            } else {
                // Hide the password
                passwordEditText.inputType = InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                binding.ivEye.setImageResource(R.drawable.eye_off) // Replace with your hidden eye icon
            }

            // Move the cursor to the end after changing the input type
            passwordEditText.setSelection(passwordEditText.text!!.length)
        }
    }

}



