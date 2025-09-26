package com.customersiddharth.Fragment

import android.app.DatePickerDialog
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.MVVM.APIModel.DashboardApi.DashBoardRequest
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentDashBoardBinding
import dagger.hilt.android.AndroidEntryPoint
import java.util.Calendar
import javax.inject.Inject

@AndroidEntryPoint
class DashBoardFragment : BaseFragment<FragmentDashBoardBinding>(){
    @Inject
    lateinit var viewModel: AuthViewModel
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentDashBoardBinding = FragmentDashBoardBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setOnClickListener()
        dashBoardApi()

    }
    private fun setOnClickListener() {
        binding.etDateFrom.setOnClickListener {
            showDatePickerFrom()
        }
        binding.etDateTo.setOnClickListener {
            showDatePickerTo()
        }
        binding.tvFilter.setOnClickListener {
            dashBoardApiByDate()
        }
        binding.ivBack.setOnClickListener{
            findNavController().navigateUp()
        }
        binding.tvPendingView.setOnClickListener {
            findNavController().navigate(DashBoardFragmentDirections.actionDashBoardFragmentToTotalPendingEmiFragment())
        }
        binding.tvActiveView.setOnClickListener {
            findNavController().navigate(DashBoardFragmentDirections.actionDashBoardFragmentToTotalActiveEmiFragment())
        }

        binding.tvCancelView.setOnClickListener {
            findNavController().navigate(DashBoardFragmentDirections.actionDashBoardFragmentToTotalCancelEmiFragment())
        }
        binding.tvCompleteView.setOnClickListener {
            findNavController().navigate(DashBoardFragmentDirections.actionDashBoardFragmentToTotalCompleteEmiFragment())
        }
    }

    private fun showDatePickerTo() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(requireContext(), { _, selectedYear, selectedMonth, selectedDay ->
            val formattedDate = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear)
            binding.etDateTo.setText(formattedDate)
        }, year, month, day)

        datePickerDialog.show()
    }
    private fun showDatePickerFrom() {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        val datePickerDialog = DatePickerDialog(requireContext(), { _, selectedYear, selectedMonth, selectedDay ->
            val formattedDate = String.format("%02d/%02d/%04d", selectedDay, selectedMonth + 1, selectedYear)
            binding.etDateFrom.setText(formattedDate)
        }, year, month, day)

        datePickerDialog.show()
    }

    private fun dashBoardApi(){
        val retailerId = MySharedPreferences(requireContext()).getRetailerId()
        viewModel.dashboardApiFun(DashBoardRequest("",retailerId.toString(),"",))
        viewModel.dashboardApiLiveData.observe(viewLifecycleOwner){
            try {
                if (it.status == "success"){
                    showErrorSnackBar(it.msg,false)
                    binding.tvActiveEmi.text = it.counts.Active.toString()
                    binding.tvCancelEmi.text = it.counts.Cancelled.toString()
                    binding.tvCompleteEmi.text = it.counts.Completed.toString()
                    binding.tvPendingEmi.text = it.counts.Pending.toString()
                }
            }catch (e:Exception){

            }
        }
    }
    private fun dashBoardApiByDate(){
        val fromDate = binding.etDateFrom.text.toString()
        val toDate = binding.etDateTo.text.toString()
        val retailerId = MySharedPreferences(requireContext()).getRetailerId()
        viewModel.dashboardApiFun(DashBoardRequest(toDate,retailerId.toString(),fromDate))
        viewModel.dashboardApiLiveData.observe(viewLifecycleOwner){
            try {
                if (it.status == "success"){
                    showErrorSnackBar(it.msg,false)
                    binding.tvActiveEmi.text = it.counts.Active.toString()
                    binding.tvCancelEmi.text = it.counts.Cancelled.toString()
                    binding.tvCompleteEmi.text = it.counts.Completed.toString()
                    binding.tvPendingEmi.text = it.counts.Pending.toString()
                }
            }catch (e:Exception){

            }
        }
    }
}