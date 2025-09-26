package com.customersiddharth.MVVM.ViewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.customersiddharth.MVVM.APIModel.AddEmi.EmiRequest
import com.customersiddharth.MVVM.APIModel.AddEmi.EmiResponse
import com.customersiddharth.MVVM.APIModel.AddRetailer.AddRetailerRequest
import com.customersiddharth.MVVM.APIModel.AddRetailer.AddRetailerResponse
import com.customersiddharth.MVVM.APIModel.AllEmiListApi.AllEmiListReq
import com.customersiddharth.MVVM.APIModel.AllEmiListApi.AllEmiListRes
import com.customersiddharth.MVVM.APIModel.CheckCustomerAadhar.CheckCustomerAadharRes
import com.customersiddharth.MVVM.APIModel.CheckCustomerAadhar.CheckCustomerAdharReq
import com.customersiddharth.MVVM.APIModel.City.CityRequest
import com.customersiddharth.MVVM.APIModel.City.CityResponse
import com.customersiddharth.MVVM.APIModel.CustomerDetails.CustomerDetailsReq
import com.customersiddharth.MVVM.APIModel.CustomerDetails.CustomerDetailsRes
import com.customersiddharth.MVVM.APIModel.CustomerList.CustomerListReq
import com.customersiddharth.MVVM.APIModel.CustomerList.CustomerListRes
import com.customersiddharth.MVVM.APIModel.DashboardApi.DashBoardRequest
import com.customersiddharth.MVVM.APIModel.DashboardApi.DashBoardRes
import com.customersiddharth.MVVM.APIModel.EmiDetails.EmiDetailsReq
import com.customersiddharth.MVVM.APIModel.EmiDetails.EmiDetailsRes
import com.customersiddharth.MVVM.APIModel.GetCustomer.GetCustomerReq
import com.customersiddharth.MVVM.APIModel.GetCustomer.GetCustomerRes
import com.customersiddharth.MVVM.APIModel.GetEmiDetails.GetEmiDetailReq
import com.customersiddharth.MVVM.APIModel.GetEmiDetails.GetEmiDetailRes
import com.customersiddharth.MVVM.APIModel.GetEmiState.EmiStateRequest
import com.customersiddharth.MVVM.APIModel.GetEmiState.EmiStateResponse
import com.customersiddharth.MVVM.APIModel.PayEmiCash.PayEmiCashReq
import com.customersiddharth.MVVM.APIModel.PayEmiCash.PayEmiCashRes
import com.customersiddharth.MVVM.APIModel.PinCode.PinCodeRequest
import com.customersiddharth.MVVM.APIModel.PinCode.PinCodeResponse
import com.customersiddharth.MVVM.APIModel.PrimaryNumberVerify.PrimaryNumVerifyRes
import com.customersiddharth.MVVM.APIModel.PrimaryNumberVerify.primaryNumVerifyReq
import com.customersiddharth.MVVM.APIModel.Product.ProductRequest
import com.customersiddharth.MVVM.APIModel.Product.ProductResponse
import com.customersiddharth.MVVM.APIModel.ProductList.ProductListRequest
import com.customersiddharth.MVVM.APIModel.ProductList.ProductsListResponse
import com.customersiddharth.MVVM.APIModel.SendOtpEmail.SendOtpEmailReq
import com.customersiddharth.MVVM.APIModel.SendOtpEmail.SendOtpEmailRes
import com.customersiddharth.MVVM.APIModel.SendOtpPrimaryNum.SendOtpPrimaryNumReq
import com.customersiddharth.MVVM.APIModel.SendOtpPrimaryNum.SendOtpPrimaryNumResp
import com.customersiddharth.MVVM.APIModel.States.AllStatesResponse
import com.customersiddharth.MVVM.APIModel.TenureLoanLimit.RetailerLimitReq
import com.customersiddharth.MVVM.APIModel.TenureLoanLimit.RetailerLimitRes
import com.customersiddharth.MVVM.APIModel.VerifyMail.VerifyMailReq
import com.customersiddharth.MVVM.APIModel.VerifyMail.VerifyMailRes
import com.customersiddharth.MVVM.APIModel.login.RetailerLoginRequest
import com.customersiddharth.MVVM.APIModel.login.RetailerLoginResponse

import com.customersiddharth.MVVM.Repository.AuthRepo
import javax.inject.Inject

class AuthViewModel @Inject constructor(private val repo: AuthRepo) : ViewModel() {


    val productListLiveData: LiveData<ProductsListResponse>
        get() = repo.productList

    fun productListFun(page: ProductListRequest) {
        repo.productListFun(page)
    }

    val productLiveData: LiveData<ProductResponse>
        get() = repo.product

    fun productFun(pid: ProductRequest) {
        repo.productFun(pid)
    }

    val retailerLoginApiLiveData : LiveData<RetailerLoginResponse> get() = repo.retailerLoginApiLiveData
    fun retailerLoginApi(body : RetailerLoginRequest){
        repo.retailerLoginApi(body)
    }

    //Register
    val registerRetailerLiveData : LiveData<AddRetailerResponse>
        get() = repo.addRetailerLiveData
    fun registerRetailerFun(body : AddRetailerRequest){
        repo.addRetailerFun(body)
    }
    //State
    val getAllStatesLiveData : LiveData<AllStatesResponse>
        get() = repo.getAllStatesLiveData
    fun getAllStatesFun(){
        repo.getAllStatesFun()
    }
    //City
    val getAllCityLiveData : LiveData<CityResponse>
        get() = repo.getAllCityLiveData
    fun getAllCityFun(body : CityRequest){
        repo.getAllCityFun(body)
    }
    //PinCode
    val getPinCodeLiveData : LiveData<PinCodeResponse>
        get() = repo.getPinCodeLiveData
    fun getPinCode(body : PinCodeRequest){
        repo.getPinCode(body)
    }
   val  AddEmiLiveData:LiveData<EmiResponse>
       get() = repo.AddEmiLiveData
    fun AddEmiFun(body : EmiRequest){
        repo.AddEmiFun(body)
    }

    val getEmiStateLiveData : LiveData<EmiStateResponse>
        get()= repo.getEmiStateLiveData
    fun getEmiStateFun(body : EmiStateRequest){
        repo.getEmiStateFun(body)
    }

    val primaryNumVerifyLiveData : LiveData<PrimaryNumVerifyRes>
        get() = repo.primaryNumVerifyLiveData
    fun primaryNumVerifyFun(body : primaryNumVerifyReq){
        repo.primaryNumVerifyFun(body)
    }

    val sendOtpPrimaryNumLiveData : LiveData<SendOtpPrimaryNumResp>
        get() = repo.sendOtpPrimaryNumLiveData
    fun sendOtpPrimaryNumFun(body : SendOtpPrimaryNumReq){
        repo.sendOtpPrimaryNumFun(body)
    }
    val sendOtpEmailLiveData : LiveData<SendOtpEmailRes>
        get() = repo.sendOtpEmailLiveData
    fun sendOtpEmailFun(body : SendOtpEmailReq){
        repo.sendOtpEmailFun(body)
    }

    val verifyMailLiveData : LiveData<VerifyMailRes>
        get() = repo.verifyMailLiveData
    fun verifyMailFun(body : VerifyMailReq){
        repo.verifyMailFun(body)
    }

    val checkCustomerAadhaarLiveData : LiveData<CheckCustomerAadharRes>
        get() = repo.checkCustomerAadhaarLiveData
    fun checkCustomerAadhaarFun(body: CheckCustomerAdharReq){
        repo.checkCustomerAadhaarFun(body)
    }
    val customerDetailsLiveData:LiveData<CustomerDetailsRes>
        get() = repo.customerDetailsLiveData
    fun customerDetailsFun(body:CustomerDetailsReq){
        repo.customerDetailsFun(body)
    }
    val emiDetailsLiveData:LiveData<EmiDetailsRes>
        get() = repo.emiDetailsLiveData
    fun emiDetailsFun(body: EmiDetailsReq){
        repo.emiDetailsFun(body)
    }
    val customerListLiveData:LiveData<CustomerListRes>
        get() = repo.customerListLiveData
    fun customerListFun(body:CustomerListReq){
        repo.customerListFun(body)
    }

    val getCustomerLiveData:LiveData<GetCustomerRes>
        get() = repo.getCustomerLiveData
    fun getCustomerFun(body: GetCustomerReq){
        repo.getCustomerFun(body)

    }
    val getEmiDetailLiveData:LiveData<GetEmiDetailRes>
        get() = repo.getEmiDetailLiveData
    fun getEmiDetailFun(body: GetEmiDetailReq){
        repo.getEmiDetailFun(body)
    }

    val payEmiCashLiveData:LiveData<PayEmiCashRes>
        get() = repo.payEmiCashLiveData
    fun payEmiCashFun(body: PayEmiCashReq){
        repo.payEmiCashFun(body)
    }

    val retailerLimitLiveData:LiveData<RetailerLimitRes>
        get() = repo.retailerLimitLiveData
    fun retailerLimitFun(body: RetailerLimitReq){
        repo.retailerLimitFun(body)
    }

    val dashboardApiLiveData:LiveData<DashBoardRes>
        get() = repo.dashboardApiLiveData
    fun dashboardApiFun(body:DashBoardRequest){
        repo.dashboardApiFun(body)
    }
    val allEmiListApiLiveData:LiveData<AllEmiListRes>
        get() = repo.allEmiListApiLiveData
    fun allEmiListApiFun(body:AllEmiListReq){
        repo.allEmiListApiFun(body)
    }
}