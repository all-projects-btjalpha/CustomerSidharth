package com.customersiddharth.Fragment.DialogBox

import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.customersiddharth.Adapter.CityAdapter
import com.customersiddharth.Base.BaseDialogFragment
import com.customersiddharth.MVVM.APIModel.City.City
import com.customersiddharth.MVVM.APIModel.City.CityRequest
import com.customersiddharth.MVVM.APIModel.States.State
import com.customersiddharth.MVVM.ViewModel.AuthViewModel
import com.customersiddharth.R
import com.customersiddharth.databinding.FragmentCityDialogBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class CityDialogFragment(private val selectedSate: State, val onCitySelected: (City) -> Unit) : BaseDialogFragment<FragmentCityDialogBinding>() {

    @Inject
    lateinit var mainViewModel: AuthViewModel
    private  var list : List<City> =  ArrayList()

    private val cityAdapter by lazy {
        CityAdapter(onItemClicked = {
            onCitySelected(it)
            dismiss()
        })
    }

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentCityDialogBinding = FragmentCityDialogBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mainViewModel.getAllCityFun(CityRequest(selectedSate.id))

        binding.etSearchCity.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }

            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                filterState(p0.toString().trim())
            }

            override fun afterTextChanged(p0: Editable?) {

            }
        })


        setAdapter()
        cityApiResponse()

    }

    private fun setAdapter(){
        binding.rvCitySelect.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = cityAdapter
        }
    }
    private fun cityApiResponse(){
        mainViewModel.getAllCityLiveData.observe(viewLifecycleOwner){
            cityAdapter.submitList(it.cities)
            list = it.cities
        }
    }

    override fun onResume() {
        super.onResume()
        dialog?.window?.setLayout(500, 700)
        dialog!!.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
    }

    private fun filterState(searchText: String) {
        val filteredList = list.filter {
            it.city.startsWith(searchText.uppercase(), ignoreCase = true)
        }
        cityAdapter.submitList(filteredList)
    }


}