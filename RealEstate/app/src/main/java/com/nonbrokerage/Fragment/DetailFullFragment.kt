package com.nonbrokerage.Fragment

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.bumptech.glide.Glide
import com.nonbrokerage.MVVM.APIModel.GetProperty.Single.GetSinglePropertyRequest
import com.nonbrokerage.MVVM.ViewModel.AuthViewModel
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.Base.DateFormat
import com.nonbrokerage.Base.MySharedPreferences
import com.nonbrokerage.DialogBox.ImageViewPagerDialogFragment
import com.nonbrokerage.MVVM.APIModel.GetProperty.Single.GetSinglePropertyResponse
import com.nonbrokerage.MVVM.APIModel.contactToOwner.ContactToOwnerRequest
import com.nonbrokerage.MVVM.APIModel.featurerequest.MakeFeatureRequest
import com.nonbrokerage.MVVM.ViewModel.MainViewModel
import com.nonbrokerage.R
import com.nonbrokerage.adapters.EnvFacilityAdapter
import com.nonbrokerage.adapters.ReviewLayoutAdapter
import com.nonbrokerage.databinding.FragmentDetailFullBinding
import com.nonbrokerage.extensions.load
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class DetailFullFragment : BaseFragment<FragmentDetailFullBinding>() {

    private val args: DetailFullFragmentArgs by navArgs()
    private var phoneNumber: String? = null
    private var isDataLoaded = false

    @Inject
    lateinit var viewModel: AuthViewModel

    @Inject
    lateinit var mainViewModel: MainViewModel

    private val envFacilityAdapter by lazy { EnvFacilityAdapter() }
    private val reviewLayoutAdapter by lazy { ReviewLayoutAdapter() }

    private val listImages: MutableMap<ImageView, String> = mutableMapOf()

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentDetailFullBinding = FragmentDetailFullBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupToolbar()
        setupClickListeners()

        setFacilityAdapter()
        setReviewAdapter()

        fetchPropertyDetails()
        observePropertyResponse()
        observeContactOwnerResponse()
    }

    private fun setupToolbar() {
        binding.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    private fun setupClickListeners() {
        binding.cvEditProperty.setOnClickListener {
            val action = DetailFullFragmentDirections
                .actionDetailFullFragmentToEditPropertyFragment(
                    MySharedPreferences(requireContext()).getToken().toString(),
                    args.propertyId
                )
            findNavController().navigate(action)
        }

        binding.viewAllReview.setOnClickListener {
            val action = DetailFullFragmentDirections
                .actionDetailFullFragmentToReviewFragment(args.propertyId)
            findNavController().navigate(action)
        }

        binding.editReview.setOnClickListener {
            val action = DetailFullFragmentDirections
                .actionDetailFullFragmentToALLReviewFragment(args.propertyId)
            findNavController().navigate(action)
        }

        binding.tvConnectWithOwner.setOnClickListener {
            contactOwner()
        }
    }

    private fun setReviewAdapter() {
        binding.rvReview.apply {
            adapter = reviewLayoutAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setFacilityAdapter() {
        binding.rvEnvFacilities.apply {
            adapter = envFacilityAdapter
            layoutManager =
                LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }
    }

    private fun fetchPropertyDetails() {
        val token = MySharedPreferences(requireContext()).getToken()
        token?.let {
            viewModel.getSinglePropertyViewModel(GetSinglePropertyRequest(args.propertyId, it))
        }
    }

    private fun observePropertyResponse() {
        viewModel.getSinglePropertyRequestLiveData.observe(viewLifecycleOwner) { data ->
            if (data.request_contact_status == "1") {
                changeContactOwnerUI()
            }

            displayPropertyDetails(data)
            displayPropertyImages(data.property_details.property_images ?: emptyList())
            setupImageClickListeners(data.property_details.property_images ?: emptyList())

            phoneNumber = data.property_details.phone_number

            if (MySharedPreferences(requireContext()).getToken()
                    .toString() == data.property_details.uid
            ) {
                binding.cvEditProperty.visibility = View.VISIBLE
            }
        }
    }

    private fun displayPropertyDetails(data: GetSinglePropertyResponse) {
        with(data.property_details) {
            binding.propertyCategory.text = category
            binding.buildingName.text = pr_name
            binding.propertyAddress.text =
                "${city_name?.capitalize()}, ${state_name?.capitalize()} #$pincode"
            binding.propertyPrice.text = "₹ $price"
            binding.tvMonthOrYear.text = plan_type.capitalize()
            binding.tvAddress1.text = address?.capitalize()
            binding.tvAddressLine2.text = address2?.capitalize()
            binding.tvPropertyDescription.text = prop_desc?.capitalize()

            binding.tvSecurityDeposit.text = secure_deposit
            binding.tvPropertyType.text = furnished
            binding.propertyAvailability.text = avail_from
            binding.nortSouth.text = facing

            //about the Room
            aboutRoom(bedroom,bathroom,balcony,hall)
        }

        envFacilityAdapter.submitList(data.property_details.env_facilities ?: emptyList())
        val reviewList = data.property_details.reviews
        if (!reviewList.isNullOrEmpty()) {
            binding.viewAllReview.visibility = View.VISIBLE
            reviewLayoutAdapter.submitList(data.property_details.reviews ?: emptyList())
        }

    }

    private fun displayPropertyImages(images: List<String>) {
        try {
            if (images.size > 4) {
                binding.remainingImageTv.text = (images.size - 3).toString()
            }
            listImages[binding.bigImage] = images[0]
            listImages[binding.smallImage1] = images[1]
            listImages[binding.smallImage2] = images[2]
            listImages[binding.moreImg] = images[3]

            loadImagesIntoViews(images)
        } catch (e: Exception) {
            Log.e("DetailFullFragment", "Error loading images", e)
        }
    }

    private fun loadImagesIntoViews(images: List<String>) {
        with(binding) {
            bigImage.load(images[0])
            smallImage1.load(images[1])
            smallImage2.load(images[2])
            moreImg.load(images[3])
        }
    }

    private fun setupImageClickListeners(images: List<String>) {
        binding.smallImage1.setOnClickListener {
            swapImages(binding.bigImage, binding.smallImage1)
        }

        binding.smallImage2.setOnClickListener {
            swapImages(binding.bigImage, binding.smallImage2)
        }

        binding.moreImg.setOnClickListener {
            swapImages(binding.bigImage, binding.moreImg)
            if (images.size > 4) {
                ImageViewPagerDialogFragment(images)
                    .show(parentFragmentManager, "ImageViewPagerDialogFragment")
            }
        }
    }

    private fun swapImages(imageView1: ImageView, imageView2: ImageView) {
        val image1 = listImages[imageView1]
        val image2 = listImages[imageView2]

        if (image1 != null && image2 != null) {
            imageView1.load(image2)
            imageView2.load(image1)
            listImages[imageView1] = image2
            listImages[imageView2] = image1
        } else {
            Log.w(
                "DetailFullFragment",
                "Cannot swap images, one or both image references are null."
            )
        }
    }

    private fun contactOwner() {
        val token = MySharedPreferences(requireContext()).getToken()
        token?.let {
            mainViewModel.contactToOwner(ContactToOwnerRequest(args.propertyId, it))
        }
    }

    private fun observeContactOwnerResponse() {
        mainViewModel.contactToOwnerLiveData.observe(viewLifecycleOwner) {
            showErrorSnackBar(it.msg, false)
            changeContactOwnerUI()
        }
    }

    private fun changeContactOwnerUI() {
        binding.tvConnectWithOwner.apply {
            setBackgroundResource(R.drawable.background_yellow_btn)
            text = "Contact Owner Sent"
        }
    }

    private fun aboutRoom(bedroom : String,bathroom : String,balcony : String,hall:String){
        binding.aboutBedroom.apply {
            tvAbout.text =  "$bedroom Bedroom"
            ivAbout.setImageResource(R.drawable.bed_icon)
        }
        binding.aboutBathroom.apply {
            tvAbout.text =  "$bathroom Bathroom"
            ivAbout.setImageResource(R.drawable.bathtub)
        }
        binding.aboutHall.apply {
            tvAbout.text =  "$hall Hall"
            ivAbout.setImageResource(R.drawable.virtual)

        }
        binding.aboutBalcony.apply {
            tvAbout.text =  "$balcony Balcony"
            ivAbout.setImageResource(R.drawable.balcony)
        }



    }
}

