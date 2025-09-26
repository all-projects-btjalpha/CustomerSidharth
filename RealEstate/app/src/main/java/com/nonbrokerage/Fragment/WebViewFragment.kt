package com.nonbrokerage.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebViewClient
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.databinding.FragmentWebViewBinding


class WebViewFragment : BaseFragment<FragmentWebViewBinding>() {




    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentWebViewBinding =FragmentWebViewBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.webView.webViewClient = WebViewClient()

        binding.webView.loadUrl("https://www.nonbrokerage.in/term-conditions.php")
        binding.webView.settings.javaScriptEnabled = true

        binding.webView.settings.setSupportZoom(true)



    }




}