package com.example.userprofileregistration

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.example.userprofileregistration.databinding.ActivityAddProfileBinding

class AddProfileActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddProfileBinding
    private lateinit var viewModel: ProfileViewModel
    private var profileid = -1

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityAddProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        
        viewModel = ViewModelProvider(this)[ProfileViewModel::class.java]

        profileid = intent.getIntExtra("profileid", -1)
        if (profileid != -1) {
            binding.title.text = "Update Profile"
            binding.savebutton.text = "Update Profile"

            binding.nameET.setText(intent.getStringExtra("name"))
            binding.addressET.setText(intent.getStringExtra("address"))
            binding.phoneET.setText(intent.getStringExtra("phone"))
            binding.nomET.setText(intent.getStringExtra("nom"))
            binding.gmailET.setText(intent.getStringExtra("gmail"))
            binding.designationET.setText(intent.getStringExtra("designation"))
        } else {
            binding.title.text = "Add Profile"
            binding.savebutton.text = "Save Profile"
        }

        binding.savebutton.setOnClickListener {
            val name = binding.nameET.text.toString().trim()
            val address = binding.addressET.text.toString().trim()
            val phone = binding.phoneET.text.toString().trim()
            val nom = binding.nomET.text.toString().trim()
            val gmail = binding.gmailET.text.toString().trim()
            val designation = binding.designationET.text.toString().trim()

            if (name.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please fill in Name and Phone", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val userProfile = UserProfile(
                id = if (profileid == -1) 0 else profileid,
                name = name,
                address = address,
                phone = phone,
                nom = nom,
                gmail = gmail,
                designation = designation
            )

            if (profileid == -1) {
                viewModel.insertFromViewModel(userProfile)
                Toast.makeText(this, "Profile Saved", Toast.LENGTH_SHORT).show()
            } else {
                viewModel.updateFromViewModel(userProfile)
                Toast.makeText(this, "Profile Updated", Toast.LENGTH_SHORT).show()
            }
            
            finish() // Close activity and go back to the previous screen
        }
    }
}
