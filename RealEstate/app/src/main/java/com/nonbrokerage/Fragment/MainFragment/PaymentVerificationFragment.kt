package com.nonbrokerage.Fragment.MainFragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.AdapterView
import androidx.navigation.fragment.findNavController
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.Base.MySharedPreferences
import com.nonbrokerage.DialogBox.ShowVerificationCodeDialogFragment
import com.nonbrokerage.MVVM.APIModel.Payment.NumberVerify.PaymentNumberVerifyRequest
import com.nonbrokerage.MVVM.ViewModel.PaymentViewModel
import com.nonbrokerage.Model.DropdownItem
import com.nonbrokerage.R
import com.nonbrokerage.adapters.SpinnerItemAdapter
import com.nonbrokerage.databinding.FragmentPaymentVerificationBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class PaymentVerificationFragment : BaseFragment<FragmentPaymentVerificationBinding>() {

    @Inject
    lateinit var paymentViewModel: PaymentViewModel

    private var pay_type = ""

    private var dropdownItems = listOf(

        DropdownItem(R.drawable.homey, "Select Payment Type"),
        DropdownItem(R.drawable.homey, "House Rent"),

//        DropdownItem(R.drawable.school, "Office Rent"),
//        DropdownItem(R.drawable.tutionfees, "Security Deposit")
    )

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentPaymentVerificationBinding =
        FragmentPaymentVerificationBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val userNo = MySharedPreferences(requireContext()).getUserNumber()
        binding.tvUserNo.setText(userNo)

        binding.backToolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }
        // Create a custom ArrayAdapter for the Spinner
        val spinnerAdapter = SpinnerItemAdapter(requireContext(), dropdownItems)
        binding.spinner.adapter = spinnerAdapter

        binding.spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(
                parent: AdapterView<*>,
                view: View?,
                position: Int,
                id: Long
            ) {
                val selectedItem = dropdownItems[position]
                pay_type = dropdownItems[position].name
            }

            override fun onNothingSelected(parent: AdapterView<*>) {
                // Handle if needed
            }
        }


        binding.tvGetStarted.setOnClickListener {
            val name = binding.yourname.text.toString()


            if (name.isEmpty()) {
                showErrorSnackBar("Please Enter Your Name", true)
            } else if (pay_type == "Select Payment Type") {
                showErrorSnackBar("Please Select Payment Type", true)
            } else {
                paymentNumberVerifyAPICall(name, pay_type)
            }

        }

        binding.tvUserNo.setOnClickListener {
            showErrorSnackBar("Number already registered", false)
        }

        paymentNumberVerifyAPIResponse()
    }


    private fun paymentNumberVerifyAPICall(name: String, pay_type: String) {
        val uid = MySharedPreferences(requireContext()).getToken()
        val phone = MySharedPreferences(requireContext()).getUserNumber()
        if (uid != null && phone != null) {
            paymentViewModel.paymentNumberVerify(
                PaymentNumberVerifyRequest(
                    "+91",
                    name,
                    pay_type,
                    phone,
                    uid
                )
            )
        }
    }

    private fun paymentNumberVerifyAPIResponse() {
        paymentViewModel.paymentNumberVerifyLiveData.observe(viewLifecycleOwner) {
            if (it.status == "success") {
                val action =
                    PaymentVerificationFragmentDirections.actionPaymentVerificationFragmentToPayRentFragment(
                        it.pay_token
                    )
                findNavController().navigate(action)
            } else {
                showErrorSnackBar("Entered Number is not registered", false)
            }
        }
    }


}