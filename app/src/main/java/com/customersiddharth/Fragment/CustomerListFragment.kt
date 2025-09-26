package com.customersiddharth.Fragment

import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.customersiddharth.Adapter.CustomerListAdapter
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.MVVM.APIModel.CustomerList.CustomerListReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentCustomerListBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
@AndroidEntryPoint
class CustomerListFragment : BaseFragment<FragmentCustomerListBinding>(){
    @Inject
    lateinit var viewModel: AuthViewModel
    private val customerListAdapter by lazy {
        CustomerListAdapter(onClick = {
//            val action = CustomerListFragmentDirections.actionCustomerListFragmentToCustomerDetailsFragment(it.customer_id)
//            findNavController().navigate(action)
            val action = CustomerListFragmentDirections.actionCustomerListFragmentToGetCustomerFragment(it.customer_id)
            findNavController().navigate(action)
            showErrorSnackBar("clicked", false)
        })
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentCustomerListBinding = FragmentCustomerListBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

         viewModel.customerListFun(CustomerListReq("1"))
         setAdapter()
        customerListObserver()

    }
    private fun setAdapter() {
        binding.rvCustomerList.apply {
            adapter = customerListAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        }
    private fun customerListObserver() {
        viewModel.customerListLiveData.observe(viewLifecycleOwner) {
            try {

                if (it.status == "success") {
                    binding.tvTotalCustomer.text = it.total_customer
                    Log.d("TAG", "customerListObserver: ${it.total_customer}")
                    showErrorSnackBar(it.msg, false)
                    customerListAdapter.submitList(it.customers)
                }
            }catch (e:Exception){

            }
        }

    }

}