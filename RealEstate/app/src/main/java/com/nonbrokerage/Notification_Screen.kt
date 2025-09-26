package com.nonbrokerage

import android.os.Bundle

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.databinding.FragmentNotificationScreenBinding

class Notification_Screen : BaseFragment<FragmentNotificationScreenBinding>() {
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentNotificationScreenBinding = FragmentNotificationScreenBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


    }
}