package com.customersiddharth.Fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.customersiddharth.Adapter.EmiListAdapter
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.MVVM.APIModel.GetCustomer.GetCustomerReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentGetCustomerBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class GetCustomerFragment :BaseFragment<FragmentGetCustomerBinding>(){
    @Inject
    lateinit var viewModel: AuthViewModel
    private val emiListAdapter by lazy {
        EmiListAdapter(onClick = {
            findNavController().navigate(GetCustomerFragmentDirections.actionGetCustomerFragmentToGetEmiDetailsFragment(it.emi_id))
            showErrorSnackBar("clicked", false)
        })
    }
    val args: GetCustomerFragmentArgs by navArgs()

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentGetCustomerBinding=FragmentGetCustomerBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }
        getCustomerApi()
        setAdapter()
    }

       private fun getCustomerApi(){
           loader.show()
           viewModel.getCustomerFun(GetCustomerReq(args.customerId))
           viewModel.getCustomerLiveData.observe(viewLifecycleOwner){
               try {
                   if (it.status == "success"){
                       loader.dismiss()
                       showErrorSnackBar(it.msg,false)
                       binding.tvCustomerName.text = it.customer.first_name.toString()+" "+it.customer.last_name.toString()
                       binding.tvPrimaryNumber.text = it.customer.primary_num.toString()
                       binding.tvSecondaryNumber.text = it.customer.second_num.toString()
                       binding.tvEmail.text = it.customer.email.toString()
                       binding.tvDob.text = it.customer.dob.toString()
                       binding.tvGender.text = it.customer.gender.toString()
                       binding.tvOccupation.text = it.customer.occupation.toString()
                       binding.tvRetailerId.text = it.customer.rid.toString()
                       binding.tvCustomerId.text = it.customer.customer_id.toString()
                       binding.tvMonthlySalary.text = it.customer.monthly_salary.toString()
                       binding.tvAvailableDate.text = it.customer.date.toString()
                       binding.tvAvailableTime.text = it.customer.time.toString()
                       if (it.customer.approve == "1"){
                           binding.tvApprove.text = "Approved"
                       }else{
                           binding.tvApprove.text = "Not Approved"

                       }
                       Glide.with(requireContext()).load(it.customer.aadhaar_front).placeholder(R.drawable.img_default).into(binding.ivAdharFront)
                       Glide.with(requireContext()).load(it.customer.aadhaar_back).placeholder(R.drawable.img_default).into(binding.ivAdharBack)
                       Glide.with(requireContext()).load(it.customer.pan_front).placeholder(R.drawable.img_default).into(binding.ivPanFront)
                       Glide.with(requireContext()).load(it.customer.pan_back).placeholder(R.drawable.img_default).into(binding.ivPanBack)
                       Glide.with(requireContext()).load(it.customer.digital_sign).placeholder(R.drawable.img_default).into(binding.digSignture)
                       Glide.with(requireContext()).load(it.customer.profile).placeholder(R.drawable.img_default).into(binding.ivProfileImg)

                       emiListAdapter.submitList(it.emi_list)


                   }
               }catch (e:Exception){

               }
           }
       }
       private fun setAdapter(){
           binding.rvEmiList.apply {
               adapter = emiListAdapter
               layoutManager = LinearLayoutManager(requireContext())
           }
       }
}