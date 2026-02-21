package com.example.tpapi.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.tpapi.R
import com.example.tpapi.model.Users

class UserAdapter(
    private var users: List<Users>,
    private val onItemClick: (Users) -> Unit
) : RecyclerView.Adapter<UserAdapter.UserViewHolder>() {

    inner class UserViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val textName: TextView = itemView.findViewById(R.id.textName)
        val textUsername: TextView = itemView.findViewById(R.id.textUsername)
        val textEmail: TextView = itemView.findViewById(R.id.textEmail)
        val textCity: TextView = itemView.findViewById(R.id.textCity)

        init {
            itemView.setOnClickListener {
                val position = adapterPosition
                if (position != RecyclerView.NO_POSITION) {
                    onItemClick(users[position])
                }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): UserViewHolder {
        val view =
            LayoutInflater.from(parent.context).inflate(R.layout.item_user, parent, false)
        return UserViewHolder(view)
    }

    override fun getItemCount(): Int = users.size

    override fun onBindViewHolder(holder: UserViewHolder, position: Int) {
        val user = users[position]
        holder.textName.text = user.name
        holder.textUsername.text = user.username
        holder.textEmail.text = user.email
        holder.textCity.text = user.address.city
    }

    fun updateUsers(newUsers: List<Users>) {
        users = newUsers
        notifyDataSetChanged()
    }
}
