package com.customersiddharth.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.navArgs
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentWebViewBinding


class WebViewFragment : BaseFragment<FragmentWebViewBinding>() {

    val args by navArgs<WebViewFragmentArgs>()

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentWebViewBinding  = FragmentWebViewBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.webView.loadUrl(args.webLink)
    }


}