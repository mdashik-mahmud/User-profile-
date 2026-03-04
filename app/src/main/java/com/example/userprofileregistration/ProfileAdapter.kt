package com.example.userprofileregistration

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.userprofileregistration.databinding.ItemProfileBinding


class ProfileAdapter(val profileList: List<UserProfile>,
    private val onEdit: (UserProfile) -> Unit,
    private val onDelete: (UserProfile) -> Unit
): RecyclerView.Adapter<ProfileAdapter.ProfileViewHolder>() {
    inner class ProfileViewHolder(val binding: ItemProfileBinding):RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProfileViewHolder {
        val binding = ItemProfileBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ProfileViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProfileViewHolder, position: Int) {
        val profile = profileList[position]

        holder.binding.name.text = profile.name
        holder.binding.address.text = profile.address
        holder.binding.phone.text = profile.phone
        holder.binding.nom.text = profile.nom
        holder.binding.gmail.text = profile.gmail
        holder.binding.designation.text = profile.designation

        holder.binding.editBtn.setOnClickListener {
            onEdit(profile)
        }

        holder.binding.deleteBtn.setOnClickListener {
            onDelete(profile)
        }

    }

    override fun getItemCount(): Int {
        return profileList.size
    }

}