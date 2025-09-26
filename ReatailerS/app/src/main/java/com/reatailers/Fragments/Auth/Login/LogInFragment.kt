package com.reatailers.Fragments.Auth.Login

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.reatailers.Base.BaseFragment
import com.reatailers.databinding.FragmentLogInBinding


class LogInFragment : BaseFragment<FragmentLogInBinding>() {
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentLogInBinding  = FragmentLogInBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }

}