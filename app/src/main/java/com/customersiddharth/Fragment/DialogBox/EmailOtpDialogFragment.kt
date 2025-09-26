package com.customersiddharth.Fragment.DialogBox

import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.compose.ui.graphics.Color
import androidx.fragment.app.DialogFragment
import com.customersiddharth.Base.BaseFragment
import com.customersiddharth.MVVM.APIModel.VerifyMail.VerifyMailReq
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentEmailOtpDialogBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class EmailOtpDialogFragment(email : String) : DialogFragment() {
    val mail = email
    @Inject
    lateinit var viewModels: AuthViewModel
    private lateinit var binding: FragmentEmailOtpDialogBinding
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentEmailOtpDialogBinding.inflate(inflater, container, false)

        binding.tvLetSubmit.setOnClickListener {
            val otp = binding.firstPinView.text.toString()
            viewModels.verifyMailFun(VerifyMailReq(email = mail, otp = otp))
            viewModels.verifyMailLiveData.observe(viewLifecycleOwner) {
                try {
                    Toast.makeText(requireContext(), it.msg, Toast.LENGTH_SHORT).show()
                    dialog?.dismiss()
                    if (it.status == "success") {

                        dialog?.dismiss()


                    }
            }catch (e:Exception){

            }

                }
        }


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

    }

    override fun onResume() {
        super.onResume()
        dialog?.window?.setLayout(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        dialog?.window?.setBackgroundDrawable(ColorDrawable(android.graphics.Color.TRANSPARENT))

    }
}