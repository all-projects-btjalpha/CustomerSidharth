package com.nonbrokerage.MVVM.RequestBuilder

import com.nonbrokerage.Fragment.Payment.MyPayment.MyPaymentRequest
import com.nonbrokerage.Fragment.Payment.MyPayment.MyPaymentResponse
import com.nonbrokerage.MVVM.APIModel.AddProperty.AddPropertyRequest
import com.nonbrokerage.MVVM.APIModel.AddProperty.AddPropertyResponse
import com.nonbrokerage.MVVM.APIModel.Auth.Login.LoginRequest
import com.nonbrokerage.MVVM.APIModel.Auth.Login.LoginResponse

import com.nonbrokerage.MVVM.APIModel.Auth.Register.RegisterWithPhoneRequest
import com.nonbrokerage.MVVM.APIModel.Auth.Register.RegisterWithPhoneResponse
import com.nonbrokerage.MVVM.APIModel.GetProperty.Single.GetSinglePropertyRequest
import com.nonbrokerage.MVVM.APIModel.GetProperty.Single.GetSinglePropertyResponse
import com.nonbrokerage.MVVM.APIModel.HomeModel.HomePageRequest
import com.nonbrokerage.MVVM.APIModel.Locations.City.CityRequest
import com.nonbrokerage.MVVM.APIModel.Locations.City.CityResponse
import com.nonbrokerage.MVVM.APIModel.Locations.State.StateLocationsResponse
import com.nonbrokerage.MVVM.APIModel.Locations.TopLocations.TopLocationsRequest
import com.nonbrokerage.MVVM.APIModel.Locations.TopLocations.TopLocationsResponse
import com.nonbrokerage.MVVM.APIModel.NearEstate.NearEstateRequest
import com.nonbrokerage.MVVM.APIModel.Auth.OTP.VerifyOTPRequest
import com.nonbrokerage.MVVM.APIModel.Auth.OTP.VerifyOTPResponse
import com.nonbrokerage.MVVM.APIModel.Auth.ResendOTP.ResendOTPRequest
import com.nonbrokerage.MVVM.APIModel.Auth.ResendOTP.ResendOTPResponse
import com.nonbrokerage.MVVM.APIModel.ChatWithAdmin.fatch.FetchMessagesRequest
import com.nonbrokerage.MVVM.APIModel.ChatWithAdmin.fatch.FetchMessagesResponse
import com.nonbrokerage.MVVM.APIModel.ChatWithAdmin.send.SendMessagesRequest
import com.nonbrokerage.MVVM.APIModel.ChatWithAdmin.send.SendMessagesResponse
import com.nonbrokerage.MVVM.APIModel.DeleteProperty.DeletePropertyRequest
import com.nonbrokerage.MVVM.APIModel.DeleteProperty.DeletePropertyResponse
import com.nonbrokerage.MVVM.APIModel.FCM.FCMRequest
import com.nonbrokerage.MVVM.APIModel.FCM.FCMResponse
import com.nonbrokerage.MVVM.APIModel.FeaturedProperty.ALLFeaturedRequest
import com.nonbrokerage.MVVM.APIModel.FeaturedProperty.ALLFeaturedResponse
import com.nonbrokerage.MVVM.APIModel.HomeModel.HomePageResponse
import com.nonbrokerage.MVVM.APIModel.NearEstate.NearEstateResponse
import com.nonbrokerage.MVVM.APIModel.Notification.NotificationList.NotificationResponse
import com.nonbrokerage.MVVM.APIModel.Notification.NotificationList.NotificationsRequest
import com.nonbrokerage.MVVM.APIModel.Notification.NotificationScreen.NotificationCheckRequest
import com.nonbrokerage.MVVM.APIModel.Notification.NotificationScreen.NotificationCheckResponse
import com.nonbrokerage.MVVM.APIModel.Payment.AddPaymentDetails.PaymentDetailsRequest
import com.nonbrokerage.MVVM.APIModel.Payment.AddPaymentDetails.PaymentDetailsResponse
import com.nonbrokerage.MVVM.APIModel.Payment.NumberVerify.PaymentNumberVerifyRequest
import com.nonbrokerage.MVVM.APIModel.Payment.NumberVerify.PaymentNumberVerifyResponse
import com.nonbrokerage.MVVM.APIModel.Payment.VerifyOTP.VerifyPaymentNumberOTPRequest
import com.nonbrokerage.MVVM.APIModel.Payment.VerifyOTP.VerifyPaymentNumberOTPResponse
import com.nonbrokerage.MVVM.APIModel.PinCode.PinCodeRequest
import com.nonbrokerage.MVVM.APIModel.PinCode.PinCodeResponse
import com.nonbrokerage.MVVM.APIModel.Profile.GetProfileRequest
import com.nonbrokerage.MVVM.APIModel.Profile.GetProfileResponse
import com.nonbrokerage.MVVM.APIModel.Profile.UpdateProfile.UpdateProfileRequest
import com.nonbrokerage.MVVM.APIModel.Profile.UpdateProfile.UpdateProfileResponse
import com.nonbrokerage.MVVM.APIModel.Search.SearchRequest
import com.nonbrokerage.MVVM.APIModel.Search.SearchResponse
import com.nonbrokerage.MVVM.APIModel.TopUsers.TopUserRequest
import com.nonbrokerage.MVVM.APIModel.TopUsers.TopUserResponse
import com.nonbrokerage.MVVM.APIModel.contactToOwner.ContactToOwnerRequest
import com.nonbrokerage.MVVM.APIModel.contactToOwner.ContactToOwnerResponse
import com.nonbrokerage.MVVM.APIModel.editproperty.EditPropertyRequest
import com.nonbrokerage.MVVM.APIModel.editproperty.EditPropertyResponse
import com.nonbrokerage.MVVM.APIModel.favorite.addfavorite.AddFavoriteRequest
import com.nonbrokerage.MVVM.APIModel.favorite.addfavorite.AddFavoriteResponse
import com.nonbrokerage.MVVM.APIModel.favorite.getFavorites.GetFavoritesRequest
import com.nonbrokerage.MVVM.APIModel.favorite.getFavorites.GetFavoritesResponse
import com.nonbrokerage.MVVM.APIModel.favorite.removefavorite.RemoveFavoriteRequest
import com.nonbrokerage.MVVM.APIModel.favorite.removefavorite.RemoveFavoriteResponse
import com.nonbrokerage.MVVM.APIModel.featurerequest.MakeFeatureRequest
import com.nonbrokerage.MVVM.APIModel.featurerequest.MakeFeatureResponse
import com.nonbrokerage.MVVM.APIModel.review.AddReview.AddReviewRequest
import com.nonbrokerage.MVVM.APIModel.review.AddReview.AddReviewResponse
import com.nonbrokerage.MVVM.APIModel.review.AllReviewList.AllReviewListRequest
import com.nonbrokerage.MVVM.APIModel.review.AllReviewList.AllReviewListResponse

import com.nonbrokerage.MVVM.APIModel.viewproperty.ViewPropertyResponse
import com.nonbrokerage.MVVM.APIModel.viewproperty.ViewPropertyRequest
import com.nonbrokerage.MVVM.PaymentAPIModel.PaymentStatusRequest
import com.nonbrokerage.MVVM.PaymentAPIModel.PaymentStatusResponse
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Call
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST


object RequestBuilder {
    private val intercepter = HttpLoggingInterceptor().apply {
        this.level = HttpLoggingInterceptor.Level.BODY
    }
    private val client = OkHttpClient.Builder().apply { this.addInterceptor(intercepter) }.build()

    private const val BASE_URL = "https://nonbrokerage.in/api/"

    val retrofit: Retrofit =
        Retrofit.Builder().baseUrl(BASE_URL).client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
}

interface AuthService {

    @POST("signup_mobile.php")
    fun registerUserAPIService(@Body loginRequest: RegisterWithPhoneRequest): Call<RegisterWithPhoneResponse>

    @POST("verify.php")
    fun verifyOTP(@Body body: VerifyOTPRequest): Call<VerifyOTPResponse>


    @POST("login_mobile.php")
    fun loginUserAPIService(@Body loginRequest: LoginRequest): Call<LoginResponse>


    @POST("add_property.php")
    fun addPropertyAPIService(@Body addPropertyRequest: AddPropertyRequest): Call<AddPropertyResponse>

    @POST("get_property.php")
    fun getSinglePropertyAPIService(@Body getSingleProperty: GetSinglePropertyRequest): Call<GetSinglePropertyResponse>

    @POST("view_property.php")
    fun viewPropertyOfUser(@Body getUserProperty: ViewPropertyRequest): Call<ViewPropertyResponse>

    @POST("user_estates.php")
    fun getNearEstate(@Body nearEstateRequest: NearEstateRequest): Call<NearEstateResponse>

    @POST("get_user_profile.php")
    fun getProfile(@Body body: GetProfileRequest): Call<GetProfileResponse>

    @POST("get_wishist.php")
    fun getFavorite(@Body body: GetFavoritesRequest): Call<GetFavoritesResponse>

    @POST("update_user.php")
    fun updateProfileService(@Body body: UpdateProfileRequest): Call<UpdateProfileResponse>

    @GET("all_states.php")
    fun getState(): Call<StateLocationsResponse>

    @POST("fetch_city.php")
    fun getCity(@Body body: CityRequest): Call<CityResponse>

    @POST("property_review.php")
    fun addReviewApi(@Body addReviewRequest: AddReviewRequest) : Call<AddReviewResponse>

    @POST("resend_otp.php")
    fun resendOTP(@Body resendOTPRequest: ResendOTPRequest) : Call<ResendOTPResponse>

    @POST("device_token_save.php")
    fun firebaseFMCService(@Body body : FCMRequest) : Call<FCMResponse>

    @POST("user_notification_list.php")
    fun notificationsServices(@Body body : NotificationsRequest) : Call<NotificationResponse>

    @POST("notification_seen_unseen.php")
    fun notificationCheckService(@Body body : NotificationCheckRequest) : Call<NotificationCheckResponse>

}

interface OtherService {
    @POST("homepage.php")
    fun getHomePageService(@Body homePageRequest: HomePageRequest): Call<HomePageResponse>

    @POST("fetch_location_page.php")
    fun getTopLocationsService(@Body topLocationsRequest: TopLocationsRequest): Call<TopLocationsResponse>

    @POST("top_user_page.php")
    fun getTopUsersService(@Body topUserRequest: TopUserRequest): Call<TopUserResponse>

    @POST("add_wish.php")
    fun addPropertyFavorite(@Body addFavoriteRequest: AddFavoriteRequest): Call<AddFavoriteResponse>

    @POST("remove_wish.php")
    fun removePropertyFavorite(@Body removeFavoriteRequest: RemoveFavoriteRequest): Call<RemoveFavoriteResponse>

    @POST("location_property.php")
    fun searchService(@Body searchRequest : SearchRequest): Call<SearchResponse>

    @POST("user_featured_property.php")
    fun  allFeaturedProperty(@Body body: ALLFeaturedRequest) : Call<ALLFeaturedResponse>

    @POST("edit_property.php")
    fun editPropertyDetails(@Body body: EditPropertyRequest) : Call<EditPropertyResponse>

    @POST("delete_property.php")
    fun deletePropertyService(@Body body : DeletePropertyRequest) : Call<DeletePropertyResponse>

    @POST("fetch_pincode.php")
    fun fetchCityPincode(@Body body: PinCodeRequest) : Call<PinCodeResponse>

    @POST("make_featured.php")
    fun makeFeatureApi(@Body body : MakeFeatureRequest) :Call<MakeFeatureResponse>

    @POST("contact_property.php")
    fun contactToOwner(@Body body : ContactToOwnerRequest) : Call<ContactToOwnerResponse>


    @POST("view_all_rating.php")
    fun allReviewsListService(@Body body : AllReviewListRequest) : Call<AllReviewListResponse>

    @POST("user_send_msg.php")
    fun sendMessagesServices(@Body body : SendMessagesRequest) : Call<SendMessagesResponse>

    @POST("user_fetch_msg.php")
    fun fetchMessagesServices(@Body body : FetchMessagesRequest) : Call<FetchMessagesResponse>
}

interface  PaymentService{

    @POST("payment_number_verify.php")
    fun paymentNumberVerifyService(@Body body: PaymentNumberVerifyRequest) : Call<PaymentNumberVerifyResponse>

    @POST("verify.php")
    fun verifyPaymentNumberOTPService(@Body body: VerifyPaymentNumberOTPRequest) : Call<VerifyPaymentNumberOTPResponse>

    @POST("payment_details.php")
    fun addPaymentDetails(@Body body: PaymentDetailsRequest) : Call<PaymentDetailsResponse>

    @POST("payment_responce.php")
    fun paymentStatusService(@Body body: PaymentStatusRequest) : Call<PaymentStatusResponse>

    @POST("user_payment_history.php")
    fun myPaymentService(@Body body: MyPaymentRequest) : Call<MyPaymentResponse>


}