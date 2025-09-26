package com.nonbrokerage.Fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.nonbrokerage.MVVM.APIModel.TopUsers.TopUserRequest
import com.nonbrokerage.MVVM.ViewModel.MainViewModel
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.adapters.TopEstateOwnerAdapter
import com.nonbrokerage.databinding.FragmentTopEstateOwnerBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class TopEstateOwnerFragment : BaseFragment<FragmentTopEstateOwnerBinding>() {

    @Inject
    lateinit var mainViewModel: MainViewModel


    private val topOwnerAdapter by lazy {
        TopEstateOwnerAdapter(onClick = {
            val acton = TopEstateOwnerFragmentDirections.actionTopEstateOwnerFragment2ToTopUserProfileFragment(it.uid)
            findNavController().navigate(acton)
        })
    }


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentTopEstateOwnerBinding = FragmentTopEstateOwnerBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        binding.topAgentToolbar.toolbarBack.setOnClickListener {
            findNavController().navigateUp()
        }

        setTopOwnerAdapter()
        mainViewModel.getTopUser(TopUserRequest("1"))
        mainViewModel.topUserLiveData.observe(viewLifecycleOwner) {
            if (it.status == "success") {
                topOwnerAdapter.submitList(it.top_users)
            }
        }
    }

    private fun setTopOwnerAdapter() {
        binding.rvTopOwners.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvTopOwners.adapter = topOwnerAdapter

    }

}