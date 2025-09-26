package com.reatailers.Fragments.Auth.register

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.reatailers.Base.BaseFragment
import com.reatailers.DialogBox.CityDialogFragment
import com.reatailers.DialogBox.StateDialogFragment
import com.reatailers.MVVM.APIModel.Locations.PinCode.PinCodeRequest
import com.reatailers.MVVM.APIModel.Locations.States.State
import com.reatailers.MVVM.ViewModel.AuthViewModel
import com.reatailers.Model.UserLocationModel
import com.reatailers.databinding.FragmentUserLocationsRegisterBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class UserLocationsRegisterFragment : BaseFragment<FragmentUserLocationsRegisterBinding>() {

    private val args: UserLocationsRegisterFragmentArgs by navArgs()
    @Inject
    lateinit var viewModel: AuthViewModel

    private var selectedState: State? = null
    private var stateId: String? = null
    private var cityId: String? = null
    private var pinCodes: List<String> = listOf()

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserLocationsRegisterBinding = FragmentUserLocationsRegisterBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupStateSelector()
        setupCitySelector()

        // Set up "Next" button with validation
        binding.btnNxtLocations.setOnClickListener {
            validateAndNavigate()
        }
    }

    private fun validateAndNavigate() {
        val pinCode = binding.etPincode.text.toString().trim()

        when {
            stateId.isNullOrEmpty() -> showError("Please select a state.")
            cityId.isNullOrEmpty() -> showError("Please select a city.")
            pinCode.isEmpty() -> showError("Please enter a pin code.")
            else -> {
                val action = UserLocationsRegisterFragmentDirections.actionUserLocationsRegisterFragmentToUserDocumentRegisterFragment(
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
