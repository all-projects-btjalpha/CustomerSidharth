package com.customersiddharth.Fragment.OnBoarding

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Fragment.DialogBox.CityDialogFragment
import com.customersiddharth.Fragment.DialogBox.StateDialogFragment
import com.customersiddharth.MVVM.APIModel.PinCode.PinCodeRequest
import com.customersiddharth.MVVM.APIModel.States.State
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.Model.UserDoc
import com.customersiddharth.Model.UserLocationModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentUserLocationRegisterBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class UserLocationRegisterFragment : BaseFragment<FragmentUserLocationRegisterBinding>(){

    private val args:UserLocationRegisterFragmentArgs by navArgs()
    @Inject
    lateinit var viewModel: AuthViewModel

    private var selectedState: State? = null
    private var stateId: String? = null
    private var cityId: String? = null
    private var pinCodes: List<String> = listOf()
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserLocationRegisterBinding = FragmentUserLocationRegisterBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStateSelector()
        setupCitySelector()

        // Set up "Next" button with validation
        binding.btnNextLocations.setOnClickListener {
            validateAndNavigate()
        }
        binding.toolbar.toolbarBack.setOnClickListener{
            findNavController().navigateUp()
        }
    }

    private fun validateAndNavigate() {
        val pinCode = binding.etPincode.text.toString().trim()

        when {
            stateId.isNullOrEmpty() -> showError("Please select a state.")
            cityId.isNullOrEmpty() -> showError("Please select a city.")
            pinCode.isEmpty() -> showError("Please enter a pin code.")
            else -> {
                val action = UserLocationRegisterFragmentDirections.actionUserLocationRegisterFragmentToUserBankDetailsFragment(
                    UserLocationModel(stateId, cityId, pinCode, args.UserDetails)
                )
                findNavController().navigate(action)
            }
        }
    }

    private fun showError(message: String) {
        Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show()
    }

    private fun setupStateSelector() {
        binding.llState.setOnClickListener {
            StateDialogFragment(onItemSelected = { state ->
                state?.let {
                    selectedState = it
                    binding.tvState.text = it.name
                    stateId = it.id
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



