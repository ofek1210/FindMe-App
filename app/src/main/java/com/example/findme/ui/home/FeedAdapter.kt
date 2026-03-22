package com.example.findme.ui.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.findme.R
import com.example.findme.databinding.ItemFeedPostBinding

class FeedAdapter : ListAdapter<FeedPost, FeedAdapter.VH>(DIFF) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val binding = ItemFeedPostBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VH(binding)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        holder.bind(getItem(position))
    }

    class VH(private val binding: ItemFeedPostBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: FeedPost) {
            binding.textDescription.text = item.description
            binding.textLocation.text = item.location
            binding.textTime.text = item.timeLabel
            if (item.isLost) {
                binding.badgeContainer.setBackgroundResource(R.drawable.bg_home_badge_lost)
                binding.textBadge.setText(R.string.home_badge_lost)
            } else {
                binding.badgeContainer.setBackgroundResource(R.drawable.bg_home_badge_found)
                binding.textBadge.setText(R.string.home_badge_found)
            }
            binding.imagePet.setImageDrawable(null)
            binding.imagePet.setBackgroundResource(R.color.home_image_placeholder)
        }
    }

    private companion object {
        val DIFF = object : DiffUtil.ItemCallback<FeedPost>() {
            override fun areItemsTheSame(oldItem: FeedPost, newItem: FeedPost): Boolean =
                oldItem.description == newItem.description && oldItem.timeLabel == newItem.timeLabel

            override fun areContentsTheSame(oldItem: FeedPost, newItem: FeedPost): Boolean =
                oldItem == newItem
        }
    }
}
