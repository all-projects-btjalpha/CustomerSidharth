package com.customersiddharth.Adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.customersiddharth.MVVM.APIModel.States.State
import com.customersiddharth.databinding.ItemStateListBinding

class StateAdapter(val onItemClicked: (State) -> Unit) : ListAdapter<State, StateAdapter.MyViewHolder>(Diff) {
    inner   class MyViewHolder(val binding: ItemStateListBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: State) {
            binding.stateName.text = item.name
            itemView.setOnClickListener {
                onItemClicked(item)
            }
        }


    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {

        return MyViewHolder(
            ItemStateListBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<State>() {
        override fun areItemsTheSame(oldItem: State, newItem: State): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: State, newItem: State): Boolean {
            return oldItem == newItem
        }

    }


}