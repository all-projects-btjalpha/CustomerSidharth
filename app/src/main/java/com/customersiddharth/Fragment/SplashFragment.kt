package com.customersiddharth.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentSplashBinding


class SplashFragment : BaseFragment<FragmentSplashBinding>() {
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentSplashBinding = FragmentSplashBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val prefs = MySharedPreferences(requireContext())
        if (prefs.isLoggedIn()) {
             findNavController().navigate(SplashFragmentDirections.actionSplashFragmentToHomeFragment())
        }else {
            val action = SplashFragmentDirections.actionSplashFragmentToLoginFragment()
            findNavController().navigate(action)

        }
    }


}