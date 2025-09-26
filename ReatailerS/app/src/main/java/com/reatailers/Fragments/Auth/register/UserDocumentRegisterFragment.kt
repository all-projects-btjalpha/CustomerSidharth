package com.reatailers.Fragments.Auth.register

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.reatailers.Base.BaseFragment
import com.reatailers.Model.UserDoc
import com.reatailers.databinding.FragmentUserDocumentRegisterBinding
import java.io.File
import java.util.regex.Pattern

class UserDocumentRegisterFragment : BaseFragment<FragmentUserDocumentRegisterBinding>() {

    private lateinit var takePhotoLauncher: ActivityResultLauncher<Uri>
    private lateinit var pickImageLauncher: ActivityResultLauncher<String>
    private var selectedImageView: View? = null
    private var imageUri: Uri? = null
    private val args: UserDocumentRegisterFragmentArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Register launcher for taking a photo
        takePhotoLauncher =
            registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
                if (success) {
                    selectedImageView?.let { imageView ->
                        (imageView as? androidx.appcompat.widget.AppCompatImageView)?.setImageURI(imageUri)
                    }
                }
            }

        // Register launcher for picking an image from the gallery
        pickImageLauncher =
            registerForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
                uri?.let {
                    selectedImageView?.let { imageView ->
                        (imageView as? androidx.appcompat.widget.AppCompatImageView)?.setImageURI(uri)
                    }
                    imageUri = uri // Store the image URI
                }
            }
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentUserDocumentRegisterBinding =
        FragmentUserDocumentRegisterBinding.inflate(inflater, container, false)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Image selection setup
        binding.ivGst.setOnClickListener {
            selectedImageView = binding.ivGst
            openImagePicker()
        }

        binding.ivAadhaar.setOnClickListener {
            selectedImageView = binding.ivAadhaar
            openImagePicker()
        }

        binding.ivPan.setOnClickListener {
            selectedImageView = binding.ivPan
            openImagePicker()
        }

        binding.btnNextDoc.setOnClickListener {
         val gstNo = binding.etGstNumber.text.toString()
            if(!isValidGSTNo(gstNo)){
                binding.etGstNumber.error = "Invalid GST number format"
            }else{
                Toast.makeText(requireContext(),"valid GST number format",Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun openImagePicker() {
        showImagePickerDialog { option ->
            when (option) {
                0 -> takePhoto() // Take a photo
                1 -> pickImageFromGallery() // Pick from gallery
                -1 -> {} // Cancel
            }
        }
    }

    private fun takePhoto() {
//        // Create a temporary file to save the image
//        val photoFile = File(requireContext().cacheDir, "temp_image.jpg")
//        imageUri = Uri.fromFile(photoFile)
//        takePhotoLauncher.launch(imageUri)
    }

    private fun pickImageFromGallery() {
        pickImageLauncher.launch("image/*")
    }

    fun isValidGSTNo(str: String?): Boolean {
        // Regex to check valid GST (Goods and Services Tax) number
        val regex = "^[0-9]{2}[A-Z]{5}[0-9]{4}[A-Z]{1}[1-9A-Z]{1}Z[0-9A-Z]{1}$".toRegex()

        // If the string is null, return false
        if (str.isNullOrEmpty()) {
            return false
        }

        // Return if the string matched the regex
        return regex.matches(str)
    }


}