package com.customersiddharth.Fragment

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.Base.MySharedPreferences
import com.customersiddharth.MVVM.APIModel.AddEmi.EmiRequest
import com.customersiddharth.MVVM.APIModel.EmiDetails.EmiDetailsReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentDigitalSignatureBinding
import com.github.gcacace.signaturepad.views.SignaturePad
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class DigitalSignatureFragment : BaseFragment<FragmentDigitalSignatureBinding>() {
    @Inject
    lateinit var viewModel: AuthViewModel
    val args: DigitalSignatureFragmentArgs by navArgs()
    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentDigitalSignatureBinding = FragmentDigitalSignatureBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        initView()
        setClickListener()
        binding.toolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        binding.btnNxtDetails.setOnClickListener {
            binding.btnNxtDetails.isEnabled = false
            addEmiApi()
        }

    }

    private fun initView() {
       binding.signaturePad.setOnSignedListener(object : SignaturePad.OnSignedListener {
            override fun onStartSigning() {
                // Event triggered when the pad is touched
//                Toast.makeText(requireContext(), "onStartSigning() triggered!", Toast.LENGTH_SHORT)
//                    .show()
            }

            override fun onSigned() {
                // Event triggered when the pad is signed
//                Toast.makeText(requireContext(), "onSigned() triggered!", Toast.LENGTH_SHORT)
//                    .show()
            }

            override fun onClear() {
                // Event triggered when the pad is cleared
                Toast.makeText(requireContext(), "onClear() triggered!", Toast.LENGTH_SHORT)
                    .show()
            }
        })
    }

    private fun setClickListener() {
        binding.btnComplete.setOnClickListener {
            // Set the captured signature in ImageView
            binding.ivSignature.setImageBitmap(binding.signaturePad.signatureBitmap)

        }
        binding.btnClear.setOnClickListener {
            // Clear captured signature
            binding.signaturePad.clear()
        }
    }

    private fun addEmiApi(){
        val retailerId = MySharedPreferences(requireContext()).getRetailerId()
        val signatureBase64 = getStringImage(binding.signaturePad.signatureBitmap)
//        viewModel.AddEmiFun(EmiRequest(args.BankDetails.userAllDetails.aadhaarImageUriBack.toString(),
//            args.BankDetails.userAllDetails.aadhaarImageUriFront.toString(),
//            args.BankDetails.userAllDetails.aadhaarNo,
//            args.BankDetails.bank_number,args.BankDetails.bank_name,args.BankDetails.city.toString(),SignatureBase64,
//            args.BankDetails.userAllDetails.dob,args.BankDetails.userAllDetails.email,args.BankDetails.userAllDetails.firstName,
//            args.BankDetails.userAllDetails.gender,args.BankDetails.ifsc_code,"ivn",
//            args.BankDetails.userAllDetails.lastName,"lats",args.BankDetails.userAllDetails.loanAmount,
//            "long",args.BankDetails.userAllDetails.middleName,args.BankDetails.userAllDetails.monthly_salary.toString(),
//            args.BankDetails.userAllDetails.occupation,
//            args.BankDetails.userAllDetails.panImageUriBack,args.BankDetails.userAllDetails.panImageUriFront,
//            args.BankDetails.userAllDetails.panCardNo,args.BankDetails.userAllDetails.primaryNumber,args.BankDetails.userAllDetails.productId.toString(),
//            args.BankDetails.userAllDetails.userProfileImg,retailerId.toString(),args.BankDetails.userAllDetails.secondaryNumber,
//            args.BankDetails.state.toString(),args.BankDetails.userAllDetails.tender_month,"321"
//            ))
        loader.show()
        viewModel.emiDetailsFun(EmiDetailsReq(
            args.EmiDetails.additional_pay.toString(), args.EmiDetails.customerId, args.EmiDetails.city.toString(),
            signatureBase64,args.EmiDetails.down_payment,args.EmiDetails.imei_number,args.EmiDetails.imei_number_second.toString(),args.EmiDetails.loan_amount,args.EmiDetails.productId,
            args.EmiDetails.userProfileImage.toString(),args.EmiDetails.state.toString(),args.EmiDetails.tender_month))

        viewModel.emiDetailsLiveData.observe(viewLifecycleOwner){
            try {
                if (it.status == "success"){
                    loader.dismiss()
                    findNavController().navigate(DigitalSignatureFragmentDirections.actionDigitalSignatureFragmentToCustomerListFragment())
                    showErrorSnackBar(it.msg,false)
                }
            }catch (e:Exception){

            }
        }
    }

}