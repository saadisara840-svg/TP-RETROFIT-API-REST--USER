package com.example.tpapi.view

import android.os.Bundle
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.tpapi.R
import com.example.tpapi.viewModel.UserViewModel

class DetailActivity : AppCompatActivity() {

    private val viewModel: UserViewModel by viewModels()

    private lateinit var textName: TextView
    private lateinit var textUsername: TextView
    private lateinit var textEmail: TextView
    private lateinit var textPhone: TextView
    private lateinit var textWebsite: TextView
    private lateinit var textAddress: TextView
    private lateinit var textCompany: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val userId = intent.getIntExtra("USER_ID", -1)


        textName = findViewById(R.id.textName)
        textUsername = findViewById(R.id.textUsername)
        textEmail = findViewById(R.id.textEmail)
        textPhone = findViewById(R.id.textPhone)
        textWebsite = findViewById(R.id.textWebsite)
        textAddress = findViewById(R.id.textAddress)
        textCompany = findViewById(R.id.textCompany)

        viewModel.users.observe(this) { users ->
            val user = users.find { it.id == userId }
            user?.let { showUserDetails(it) }
        }

        viewModel.fetchUsers()
    }

    private fun showUserDetails(user: com.example.tpapi.model.Users) {
        textName.text = user.name
        textUsername.text = user.username
        textEmail.text = user.email
        textPhone.text = "${user.phone}"
        textWebsite.text = user.website
        textAddress.text =
            "${user.address.street}, ${user.address.suite}, ${user.address.city}, ${user.address.zipcode}"
        textCompany.text =
            "${user.company.name}\n${user.company.catchPhrase}\n${user.company.bs}"
    }
}
