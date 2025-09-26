package com.customersiddharth.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.customersiddharth.MVVM.APIModel.City.City
import com.customersiddharth.databinding.ItemCityBinding

class CityAdapter (val onItemClicked: (City) -> Unit) : ListAdapter<City, CityAdapter.MyViewHolder>(
    Diff
) {
    inner  class MyViewHolder(val binding: ItemCityBinding)  : RecyclerView.ViewHolder(binding.root){

        fun bind(item : City){
            binding.cityName.text = item.city
            itemView.setOnClickListener {
                onItemClicked(item)
            }

        }

    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return  MyViewHolder(ItemCityBinding.inflate(LayoutInflater.from(parent.context),parent,false))
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))

    }

    object  Diff : DiffUtil.ItemCallback<City>() {
        override fun areItemsTheSame(oldItem: City, newItem: City): Boolean {
            return  oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: City, newItem: City): Boolean {
            return  oldItem == newItem
        }
    }


}