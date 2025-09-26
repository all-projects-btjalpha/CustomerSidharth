package com.nonbrokerage.Fragment.MainFragment

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.Base.MySharedPreferences
import com.nonbrokerage.Fragment.BottomSheet.SearchFilterFragment
import com.nonbrokerage.MVVM.APIModel.Search.SearchRequest
import com.nonbrokerage.MVVM.ViewModel.MainViewModel
import com.nonbrokerage.adapters.searchItemAdapter
import com.nonbrokerage.databinding.FragmentSearchBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class SearchFragment : BaseFragment<FragmentSearchBinding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel
    private val searchAdapter by lazy {
        searchItemAdapter(onclick = {
            val action = SearchFragmentDirections.actionSearchFragmentToDetailFullFragment(it.property_id)
            findNavController().navigate(action)

        }, clickOnLike = {
            addToWishListBaseAPI(it.property_id)
            }, clickOnUnLike = {
            removeToWishListBaseAPI(it.property_id)
        }
        )
    }

    private val args: SearchFragmentArgs by navArgs()

    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentSearchBinding = FragmentSearchBinding.inflate(layoutInflater)


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        //back
        binding.toolbarBack1.setOnClickListener{
            findNavController().navigateUp()
        }

        searchApiCall("","")
        setAdapter()
        try {
            if (args.searchFilter.equals("")) {

            } else {
                binding.etSearchBar.setText(args.searchFilter + "")
                searchApiCall("", args.searchFilter.toString().trim())
            }

        } catch (e: Exception) {


        }



        binding.etSearchBar.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {

            }
            override fun onTextChanged(p0: CharSequence?, p1: Int, p2: Int, p3: Int) {
                searchApiCall("", p0.toString())
            }
            override fun afterTextChanged(p0: Editable?) {

            }
        })

        binding.cvSearchFilter.setOnClickListener {
            SearchFilterFragment(clickOnFilter = {
                searchApiCall(it, binding.etSearchBar.text.toString())
            }).show(childFragmentManager, "")
        }
        searchAPIResponse()

    }

    private fun setAdapter() {
        binding.rvSearchResult.layoutManager = LinearLayoutManager(requireContext())
        binding.rvSearchResult.adapter = searchAdapter
    }

    private fun searchApiCall(category: String, text: String) {
        val uid = MySharedPreferences(requireContext()).getToken()
        if (uid != null) {
            mainViewModel.searchViewModel(SearchRequest(category, text, "1", uid))
        }
    }

    private fun searchAPIResponse() {
        mainViewModel.searchLiveData.observe(viewLifecycleOwner) {
            Log.d("Search1245678->", it.toString() + "")
            if (it.status.equals("success")){
//                searchAdapter.currentList.clear()
                searchAdapter.submitList(it.search_location_property.properties)

            } else {

            }


        }
    }
}