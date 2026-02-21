package com.example.tpapi.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.tpapi.R
import com.example.tpapi.adapter.UserAdapter
import com.example.tpapi.viewModel.UserViewModel

class MainActivity : AppCompatActivity() {

    private val viewModel: UserViewModel by viewModels()
    private lateinit var recyclerView: RecyclerView
    private lateinit var adapter: UserAdapter
    private lateinit var buttonLoad: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerViewUsers)
        recyclerView.layoutManager = LinearLayoutManager(this)

        adapter = UserAdapter(emptyList()) { user ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("USER_ID", user.id)
            startActivity(intent)
        }
        recyclerView.adapter = adapter


        buttonLoad = findViewById(R.id.buttonLoadUsers)

        buttonLoad.setOnClickListener {
            viewModel.fetchUsers()
        }

        viewModel.users.observe(this) { users ->
            adapter.updateUsers(users)
        }
    }
}
