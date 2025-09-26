package com.nonbrokerage.adapters
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.nonbrokerage.MVVM.APIModel.FeaturedProperty.Property
import com.nonbrokerage.R
import com.nonbrokerage.databinding.ItemPropertyLayoutBinding


class FeaturedSearchAdapter(
    val onclick: (Property) -> Unit,
    val clickOnLike: (Property) -> Unit,
    val clickOnUnLike: (Property) -> Unit
) : ListAdapter<Property, FeaturedSearchAdapter.MyViewHolder>(Diff) {
    inner class MyViewHolder(val binding: ItemPropertyLayoutBinding) :
        RecyclerView.ViewHolder(binding.root) {
        var favoritList = 0
        fun bind(item: Property) {
            Glide.with(binding.root.context).load(item.images[0]).placeholder(R.drawable.home_ph) .into(binding.ivPropertyImage)
            binding.tvHomeSaleTitle.text = item.pr_name
            binding.tvLocationCity.text = item.city_name
            binding.tvLocationState.text = item.state_name
            if (item.wishlist == 1) {
                favoritList = 1
                binding.ivHeartIcon.setImageResource(R.drawable.like_heart)
            }
            else {
                favoritList = 0
                binding.ivHeartIcon.setImageResource(R.drawable.unlike_heart)
            }


            binding.ivHeartIcon.setOnClickListener {
                if (favoritList == 1) {
                    favoritList = 0
                    clickOnUnLike(item)
                    binding.ivHeartIcon.setImageResource(R.drawable.unlike_heart)

                } else {
                    favoritList = 1
                    clickOnLike(item)
                    binding.ivHeartIcon.setImageResource(R.drawable.like_heart)
                }
            }
            itemView.setOnClickListener {
                onclick(item)
            }

        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        return MyViewHolder(
            ItemPropertyLayoutBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )
        )
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    object Diff : DiffUtil.ItemCallback<Property>() {
        override fun areItemsTheSame(oldItem: Property, newItem: Property): Boolean {
            return oldItem == newItem
        }

        override fun areContentsTheSame(oldItem: Property, newItem: Property): Boolean {
            return oldItem == newItem
        }
    }


}