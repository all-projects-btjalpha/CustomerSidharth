package com.customersiddharth.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.bumptech.glide.Glide
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.MVVM.APIModel.Product.ProductRequest
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentLoginBinding
import com.customersiddharth.databinding.FragmentProductDetailsBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class ProductDetailsFragment : BaseFragment<FragmentProductDetailsBinding>() {

    @Inject
    lateinit var authViewModel: AuthViewModel
    var link = ""

    val args by navArgs<ProductDetailsFragmentArgs>()

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentProductDetailsBinding  = FragmentProductDetailsBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        authViewModel.productFun(ProductRequest(args.productId))
        authViewModel.productLiveData.observe(viewLifecycleOwner){
            try {
                Glide.with(requireContext()).load(it.product.image).into(binding.productImage)
                binding.productTitle.text = it.product.title
                binding.productPrice.text = "₹ ${it.product.price}"
                binding.productDescription.text = it.product.description
                link = it.product.prod_link
            }catch (_:Exception){

            }

        }
        binding.tvEmi.setOnClickListener {
//            val action = ProductDetailsFragmentDirections.actionProductDetailsFragmentToUserDetailsFragment(args.productId)
//            findNavController().navigate(action)
            val action = ProductDetailsFragmentDirections.actionProductDetailsFragmentToAdharVerifyFragment(args.productId)
            findNavController().navigate(action)
        }

        binding.productLink.setOnClickListener {
            val link = it.toString()
            val action = ProductDetailsFragmentDirections.actionProductDetailsFragmentToWebViewFragment(link)
            findNavController().navigate(action)
        }


    }


}