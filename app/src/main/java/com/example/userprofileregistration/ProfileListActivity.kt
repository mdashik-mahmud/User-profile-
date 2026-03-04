package com.example.userprofileregistration

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.userprofileregistration.databinding.ActivityProfileListBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

/**
 * Activity responsible for displaying a list of registered user profiles.
 *
 * This activity handles the initialization of the profile list view,
 * manages window insets for edge-to-edge display, and serves as the
 * main entry point for viewing saved user information.
 */
class ProfileListActivity : AppCompatActivity() {
    private lateinit var binding: ActivityProfileListBinding
    private lateinit var viewModel: ProfileViewModel

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityProfileListBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnAdd.setOnClickListener {
            startActivity(Intent(this, AddProfileActivity::class.java))
        }

        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        viewModel.profilesLiveData.observe(this) { list ->
            binding.countTv.text = "Total Profiles : ${list.size}"

            val adapter = ProfileAdapter(list,
                onEdit = { profile ->
                    val intent = Intent(this@ProfileListActivity, AddProfileActivity::class.java)
                    intent.putExtra("profileid", profile.id) // Changed key from "profile" to "profileid"
                    intent.putExtra("name", profile.name)
                    intent.putExtra("address", profile.address)
                    intent.putExtra("phone", profile.phone)
                    intent.putExtra("nom", profile.nom)
                    intent.putExtra("gmail", profile.gmail)
                    intent.putExtra("designation", profile.designation)
                    startActivity(intent)
                },
                onDelete = { profile ->
                    val view = layoutInflater.inflate(R.layout.dialog_delete, null)
                    val dialog = MaterialAlertDialogBuilder(this)
                        .setView(view)
                        .create()
                    view.findViewById<Button>(R.id.btnConfirmDelete).setOnClickListener {
                        viewModel.deleteFromViewModel(profile)
                        dialog.dismiss()
                    }
                    dialog.show()
                }
            )
            binding.recyclerView.adapter = adapter
        }
    }

    override fun onResume() {
        super.onResume()
        viewModel.loadNotesFromViewModel()
    }
}
