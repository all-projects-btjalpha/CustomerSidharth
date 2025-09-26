package com.nonbrokerage.MVVM.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.nonbrokerage.Fragment.Payment.MyPayment.MyPaymentRequest
import com.nonbrokerage.Fragment.Payment.MyPayment.MyPaymentResponse
import com.nonbrokerage.MVVM.APIModel.Payment.AddPaymentDetails.PaymentDetailsRequest
import com.nonbrokerage.MVVM.APIModel.Payment.AddPaymentDetails.PaymentDetailsResponse
import com.nonbrokerage.MVVM.APIModel.Payment.NumberVerify.PaymentNumberVerifyRequest
import com.nonbrokerage.MVVM.APIModel.Payment.NumberVerify.PaymentNumberVerifyResponse
import com.nonbrokerage.MVVM.APIModel.Payment.VerifyOTP.VerifyPaymentNumberOTPRequest
import com.nonbrokerage.MVVM.APIModel.Payment.VerifyOTP.VerifyPaymentNumberOTPResponse
import com.nonbrokerage.MVVM.PaymentAPIModel.PaymentStatusRequest
import com.nonbrokerage.MVVM.PaymentAPIModel.PaymentStatusResponse
import com.nonbrokerage.MVVM.Repository.PaymentRepo
import javax.inject.Inject

class PaymentViewModel  @Inject constructor(private val repo: PaymentRepo) : ViewModel(){

    //  Payment Number Verify
    val paymentNumberVerifyLiveData   : LiveData<PaymentNumberVerifyResponse>
        get() = repo.paymentNumberVerifyLiveData

    fun paymentNumberVerify(body : PaymentNumberVerifyRequest){
        repo.paymentNumberVerifyFun(body)
    }


    // add Payment Details
    val addPaymentDetailsLiveData   : LiveData<PaymentDetailsResponse>
        get() = repo.addPaymentDetailsLiveData
    fun addPaymentDetails(body : PaymentDetailsRequest){
        repo.addPaymentDetailsFun(body)
    }

    val paymentStatusLiveData   : LiveData<PaymentStatusResponse>
    get() = repo.paymentStatusLiveData
    fun paymentStatus(body : PaymentStatusRequest){
        repo.paymentStatusFun(body)
    }

    val myPaymentLiveData   : LiveData<MyPaymentResponse>
    get() = repo.myPaymentLiveData
    fun myPayment(body : MyPaymentRequest){
        repo.myPaymentFun(body)
    }




}