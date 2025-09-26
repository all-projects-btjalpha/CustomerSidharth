package com.nonbrokerage.Fragment.MainFragment

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.nonbrokerage.Base.BaseFragment
import com.nonbrokerage.Base.MySharedPreferences
import com.nonbrokerage.FavoriteAdapter
import com.nonbrokerage.MVVM.APIModel.favorite.getFavorites.GetFavoritesRequest
import com.nonbrokerage.MVVM.ViewModel.MainViewModel
import com.nonbrokerage.databinding.FragmentFavoriteBinding
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class FavoriteFragment : BaseFragment<FragmentFavoriteBinding>() {

    @Inject
    lateinit var viewModel: MainViewModel


    private val favoriteAdapter by lazy {
        FavoriteAdapter(onClick = {
            val action =
                FavoriteFragmentDirections.actionFavoriteFragmentToDetailFullFragment(it.property_id)
            findNavController().navigate(action)
        }, clickOnLike = {
            addToWishListBaseAPI(it.property_id)
        }, clickOnUnLike = {
            removeToWishListBaseAPI(it.property_id)
        })
    }


    override fun getFragmentBinding(
        inflater: LayoutInflater,
        container: ViewGroup?
    ): FragmentFavoriteBinding = FragmentFavoriteBinding.inflate(layoutInflater)

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.idToolbarFavorite.toolbarBack.visibility = View.GONE
        binding.idToolbarFavorite.toolbarTitle.text = "Favorite"

        viewModel.getFavorite(
            GetFavoritesRequest(
                MySharedPreferences(requireContext()).getToken().toString()
            )
        )

        binding.rvFavorite.apply {
            adapter = favoriteAdapter
            layoutManager = GridLayoutManager(requireContext(), 2)
        }

        viewModel.getFavoriteLiveData.observe(viewLifecycleOwner) {
            if (it.status.equals("success")) {
                favoriteAdapter.submitList(it.properties)

                if(it.properties.isNotEmpty()){
                    binding.favoriteSimmer.visibility = View.GONE
                    binding.rvFavorite.visibility = View.VISIBLE
                }else{
                    binding.favoriteSimmer.visibility = View.GONE
                    binding.llFavoriteProperty.visibility = View.VISIBLE
                }



                Log.d("FavoriteFragment123456yu", "Status: ${it.properties}")
            } else {
                binding.favoriteSimmer.visibility = View.GONE
                binding.llFavoriteProperty.visibility = View.VISIBLE
            }

        }


    }
}