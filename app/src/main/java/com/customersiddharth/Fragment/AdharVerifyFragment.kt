package com.customersiddharth.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.MVVM.APIModel.CheckCustomerAadhar.CheckCustomerAdharReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentAdharVerifyBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlin.math.truncate

@AndroidEntryPoint
class AdharVerifyFragment : BaseFragment<FragmentAdharVerifyBinding>(){
    @Inject
    lateinit var viewModel: AuthViewModel
    val args : AdharVerifyFragmentArgs by navArgs()
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentAdharVerifyBinding = FragmentAdharVerifyBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }


        binding.tvVerifyNumber.setOnClickListener {
            if (validate()){
                checkCustomerAdhar()
            }
        }

    }
    private fun checkCustomerAdhar(){
        val adhar_number = binding.etAadhaarNumber.text.toString()
        val retailer_id = MySharedPreferences(requireContext()).getRetailerId()

            viewModel.checkCustomerAadhaarFun(
                CheckCustomerAdharReq(
                    adhar_number,
                    retailer_id.toString()
                )
            )
            viewModel.checkCustomerAadhaarLiveData.observe(viewLifecycleOwner) {
                try {
                    if (it.status == "added") {
                        showErrorSnackBar(it.msg, false)
                        val cutomer_id = it.customer_id
                        val action = AdharVerifyFragmentDirections.actionAdharVerifyFragmentToUserDetailsFragment(args.productId,cutomer_id)
                        findNavController().navigate(action)

                    }
                    if (it.status == "fetched"){
                        showErrorSnackBar(it.msg,false)
                        val customerId = it.customer_id
                        val action = AdharVerifyFragmentDirections.actionAdharVerifyFragmentToEmiDetailsFragment(args.productId,customerId)
                        findNavController().navigate(action)


                    }

                } catch (e: Exception) {

                }
            }
        }

    private fun validate():Boolean{
        val adhar_number = binding.etAadhaarNumber.text.toString()
        if (adhar_number.isEmpty()){
            showErrorSnackBar("Please Enter Aadhar Number",false)
            return false
        }
        if (adhar_number.length != 12){
            showErrorSnackBar("Please Enter Valid Aadhar Number",false)
            return false
        }

        return true
    }

}