package com.customersiddharth.Fragment.DashBoardAllView

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.customersiddharth.Adapter.AllEmiListAdapter
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.Fragment.AllEmiListFragmentDirections
import com.customersiddharth.MVVM.APIModel.AllEmiListApi.AllEmiListReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentTotalActiveEmiBinding
import com.customersiddharth.databinding.FragmentTotalCancelEmiBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class TotalActiveEmiFragment : BaseFragment<FragmentTotalActiveEmiBinding>(){
    @Inject
    lateinit var viewModel: AuthViewModel
    private val allEmiListAdapter by lazy {
        AllEmiListAdapter(onClick = {
            findNavController().navigate(TotalActiveEmiFragmentDirections.actionTotalActiveEmiFragmentToGetEmiDetailsFragment(it.emi_id))
        }
        ) }
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentTotalActiveEmiBinding = FragmentTotalActiveEmiBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setAdapter()
        allEmiListApi()
        binding.ivBack.setOnClickListener{
            findNavController().navigateUp()
        }
    }

    private fun setAdapter(){
        binding.rvAllEmi.apply {
            adapter = allEmiListAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

    }
    private fun allEmiListApi(){
        val retailerId = MySharedPreferences(requireContext()).getRetailerId()
        viewModel.allEmiListApiFun(AllEmiListReq(retailerId.toString(),"1"))
        viewModel.allEmiListApiLiveData.observe(viewLifecycleOwner){
            try {
                if (it.status == "success"){
                    showErrorSnackBar(it.msg,false)
                    allEmiListAdapter.submitList(it.emi_details)
                }
            }catch (e:Exception){

            }
        }
    }
}