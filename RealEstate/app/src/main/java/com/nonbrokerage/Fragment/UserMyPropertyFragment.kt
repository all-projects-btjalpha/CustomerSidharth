package com.nonbrokerage.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.Base.MySharedPreferences
import com.nonbrokerage.Fragment.Profile.ProfileFragmentDirections
import com.nonbrokerage.MVVM.APIModel.Profile.GetProfileRequest
import com.nonbrokerage.MVVM.APIModel.viewproperty.ViewPropertyRequest
import com.nonbrokerage.MVVM.ViewModel.AuthViewModel
import com.nonbrokerage.MVVM.ViewModel.MainViewModel
import com.nonbrokerage.R
import com.nonbrokerage.adapters.UserPropertyAdapter
import com.nonbrokerage.databinding.FragmentUserMyPropertyBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class UserMyPropertyFragment : BaseFragment<FragmentUserMyPropertyBinding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel

    @Inject
    lateinit var authViewModel: AuthViewModel

    private val userPropertyAdapter by lazy {
        UserPropertyAdapter(onItemClicked = {
            val action = UserMyPropertyFragmentDirections.actionUserMyPropertyFragmentToDetailFullFragment(it.property_id)
            findNavController().navigate(action)
        }, clickOnLike = {
            addToWishListBaseAPI(it.property_id)
        }, clickOnUnLike = {
            removeToWishListBaseAPI(it.property_id)
        }, notVerified = {
            showErrorSnackBar("Property is not verified, please contact admin", true)
        }, onEditIconClicked = { property ->  // Handle edit icon click

        }

        )
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserMyPropertyBinding = FragmentUserMyPropertyBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)



        binding.llEmptyProperty.setOnClickListener {
        findNavController().navigate(R.id.action_userMyPropertyFragment_to_addListing1Fragment)
        }


        binding.imgBackBtn.setOnClickListener {
            findNavController().navigateUp()
        }
        getUserProfile()
        setPropertyAdapter()
        getUserProperty()
        propertyAPICall()

    }

    private fun getUserProfile() {
        val token = MySharedPreferences(requireContext()).getToken()
        if (token != null) {
            authViewModel.getProfile(GetProfileRequest(token))
        }
        authViewModel.getProfileLiveData.observe(viewLifecycleOwner) {
            if (it.status == "success") {
                binding.tvTotal.text = it.propertyCount.toString()
            }
        }
    }

    private fun setPropertyAdapter() {
        binding.rvProfileProperties.apply {
            adapter = userPropertyAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }
    }

    private fun propertyAPICall() {
        val token = MySharedPreferences(requireContext()).getToken()
        if (token != null) {
            mainViewModel.getUserPropertyViewModel(ViewPropertyRequest(token.toString()))
        }
    }
    private fun getUserProperty() {
        mainViewModel.viewPropertyLiveData.observe(viewLifecycleOwner) {
            if (it.status == "success") {
                userPropertyAdapter.submitList(it.properties)
                binding.userProfilePageSimmer.visibility = View.GONE
                binding.rvProfileProperties.visibility = View.VISIBLE
            } else {
                binding.userProfilePageSimmer.visibility = View.GONE
                binding.llEmptyProperty.visibility = View.VISIBLE
            }
        }
    }
}