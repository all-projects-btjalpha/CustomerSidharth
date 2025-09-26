package com.nonbrokerage.Fragment.Profile

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController

import com.bumptech.glide.Glide
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.Base.MySharedPreferences
import com.nonbrokerage.DialogBox.LogoutDialogBoxFragment
import com.nonbrokerage.MVVM.APIModel.Profile.GetProfileRequest
import com.nonbrokerage.MVVM.APIModel.Profile.GetProfileResponse
import com.nonbrokerage.MVVM.APIModel.Profile.User
import com.nonbrokerage.MVVM.APIModel.viewproperty.ViewPropertyRequest
import com.nonbrokerage.MVVM.ViewModel.AuthViewModel
import com.nonbrokerage.MVVM.ViewModel.MainViewModel
import com.nonbrokerage.R
import com.nonbrokerage.adapters.UserPropertyAdapter
import com.nonbrokerage.databinding.FragmentProfileBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.Locale
import javax.inject.Inject

@AndroidEntryPoint
class ProfileFragment : BaseFragment<FragmentProfileBinding>() {
    @Inject
    lateinit var mainViewModel: MainViewModel

    @Inject
    lateinit var authViewModel: AuthViewModel


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentProfileBinding {
        return FragmentProfileBinding.inflate(inflater, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupToolbar()
        setupListeners()
        observeViewModel()
        fetchUserProfile()
        fetchUserProperties()
    }

    private fun setupToolbar() {
        binding.toolbarProfile.toolbarTitle.text = "Profile"
        binding.toolbarProfile.toolbarBack.visibility = View.GONE
    }

    private fun setupListeners() {
        binding.ivLogout.setOnClickListener { showLogoutDialog() }
        binding.tvMyPayment.setOnClickListener { navigateToMyPayment() }
        binding.tvTermsCondition.setOnClickListener { navigateToWebView() }
        binding.tvEditProfile.setOnClickListener { navigateToEditProfile() }
        binding.tvMyProperty.setOnClickListener { navigateToUserProperties() }
        binding.addPropertiesBt.setOnClickListener { navigateToAddListing() }
        binding.tvChatWithAdmin.setOnClickListener { navigateToChatWithAdmin() }

    }


    private fun observeViewModel() {
        authViewModel.getProfileLiveData.observe(viewLifecycleOwner) { response ->
            if (response.status == "success") {
                setUserProfile(response.user,response.reviewCount.toString(),response.propertyCount.toString())
                saveProfile(response.user)
            } else {
                showErrorSnackBar("Failed to load profile", false)
            }
        }


    }

    private fun fetchUserProfile() {
        val token = MySharedPreferences(requireContext()).getToken()
        token?.let {
            authViewModel.getProfile(GetProfileRequest(it))
        }
    }

    private fun fetchUserProperties() {
        val token = MySharedPreferences(requireContext()).getToken()
        token?.let {
            mainViewModel.getUserPropertyViewModel(ViewPropertyRequest(it))
        }
    }

    private fun showLogoutDialog() {
        LogoutDialogBoxFragment { handleLogout() }.show(
            childFragmentManager,
            "LogoutDialogBoxFragment"
        )
    }

    private fun handleLogout() {
        MySharedPreferences(requireContext()).clearSharedPreferences()
        findNavController().navigate(R.id.action_profileFragment_to_logInFormFragment)
    }

    private fun navigateToDetail(propertyId: String) {
        val action = ProfileFragmentDirections.actionProfileFragmentToDetailFullFragment(propertyId)
        findNavController().navigate(action)
    }

    private fun navigateToMyPayment() {
        val action = ProfileFragmentDirections.actionProfileFragmentToMyPaymentFragment()
        findNavController().navigate(action)
    }

    private fun navigateToWebView() {
        findNavController().navigate(R.id.action_profileFragment_to_webViewFragment)
    }

    private fun navigateToEditProfile() {
        findNavController().navigate(R.id.action_profileFragment_to_editProfileFragment)
    }

    private fun navigateToUserProperties() {
        findNavController().navigate(R.id.action_profileFragment_to_userMyPropertyFragment)
    }

    private fun navigateToAddListing() {
        val action = ProfileFragmentDirections.actionProfileFragmentToAddListing1Fragment()
        findNavController().navigate(action)
    }

    private fun navigateToChatWithAdmin(){
        val action = ProfileFragmentDirections.actionProfileFragmentToChatWithAdminFragment()
        findNavController().navigate(action)
    }

    private fun setUserProfile(user: User ,reviewCount : String, propertyCount: String) {
        binding.tvUserName.text = user.fullname.replaceFirstChar {
            if (it.isLowerCase()) it.titlecase(
                Locale.ROOT
            ) else it.toString()
        }
        binding.tvUserPhone.text = "+91 "+user.mobile.toString()
        Glide.with(requireContext()).load(user.profileimg).placeholder(R.drawable.user_avatar)
            .into(binding.profileImage)
        binding.reviewPoint.text = reviewCount
        binding.propertyPoint.text = propertyCount
    }
    private fun saveProfile(user : User){
        MySharedPreferences(requireContext()).setUser(user.fullname,user.mobile.toString(),user.profileimg)
    }
}
