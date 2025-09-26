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
import com.customersiddharth.Adapter.EmiSheduleAdapter
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.MVVM.APIModel.GetEmiDetails.GetEmiDetailReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentGetEmiDetailsBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class GetEmiDetailsFragment : BaseFragment<FragmentGetEmiDetailsBinding>(){
    @Inject
    lateinit var viewModel:AuthViewModel
    val args: GetEmiDetailsFragmentArgs by navArgs()
    private val emiSheduleAdapter by lazy {
        EmiSheduleAdapter(onClick = {
            findNavController().navigate(GetEmiDetailsFragmentDirections.actionGetEmiDetailsFragmentToPayEmiCashFragment(it.emi_id,it.total_pay_loan.toString(),it.emi_date,it.total_pay_loan.toString()))
        })
        }
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentGetEmiDetailsBinding = FragmentGetEmiDetailsBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }
        getEmiDetailsApi()
        setAdapter()
    }
    private fun setAdapter(){
        binding.rvEmiShedule.apply {
            adapter = emiSheduleAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }
    private fun getEmiDetailsApi() {
        loader.show()
        viewModel.getEmiDetailFun(GetEmiDetailReq(args.EmiId))
        viewModel.getEmiDetailLiveData.observe(viewLifecycleOwner) {
            try {
                if (it.status == "success") {
                    loader.dismiss()
                    showErrorSnackBar(it.msg, false)

                    binding.tvCustomerId.text = it.emi_details.cid
                    binding.tvEmiId.text = it.emi_details.emi_id
                    binding.tvProductId.text = it.emi_details.pid
                    binding.tvImei.text = it.emi_details.imei_number_one
                    binding.tvImeiSecond.text = it.emi_details.imei_number_two?.toString()
                    binding.tvState.text = it.emi_details.name
                    binding.tvCity.text = it.emi_details.city
                    binding.tenureMonth.text = it.emi_details.tenure_month
                    binding.tvDownPayment.text = it.emi_details.down_payment
                    binding.tvAddititionalPay.text = it.emi_details.additional_pay
                    binding.tvStateTex.text = it.emi_details.state_tax_amt.toString()
                    binding.loanMonthly.text = it.emi_details.loan_per_month.toString()
                    binding.tvEmiDate.text = it.emi_details.emi_date?.toString() ?: "N/A"
                    binding.tvDate.text = it.emi_details.date
                    binding.tvLoanAmount.text = it.emi_details.loan_amount
                    binding.tvPanelty.text = it.emi_details.penalty?.toString() ?: "0"
                    binding.totalLoan.text = it.emi_details.total_loan.toString()
                    binding.tvSubTotalLoan.text = it.emi_details.subtotal_loan_amt.toString()

                    emiSheduleAdapter.submitList(it.emi_schedule)

                    // Set status using proper logic
                    when (it.emi_details.status) {
                        "0" -> binding.tvStatus.text = "Pending"
                        "1" -> {
                            binding.rlEmiDate.visibility = View.VISIBLE
                            binding.tvStatus.text = "Active"
                        }
                        "2" -> binding.tvStatus.text = "Complete"
                        "3" -> binding.tvStatus.text = "Cancel"
                        else -> binding.tvStatus.text = "Unknown"
                    }
                }
            } catch (e: Exception) {
                Log.e("Error", "Exception in getEmiDetailsApi: ${e.message}")
            }
        }
    }





}