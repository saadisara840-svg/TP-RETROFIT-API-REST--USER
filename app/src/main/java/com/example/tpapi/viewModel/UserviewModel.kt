package com.example.tpapi.viewModel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tpapi.model.Users
import com.example.tpapi.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _users = MutableLiveData<List<Users>>()
    val users: LiveData<List<Users>> = _users

    private val _user = MutableLiveData<Users?>()
    val user: LiveData<Users?> = _user

    fun fetchUsers() {
        viewModelScope.launch {
            _users.value = repository.getUsers()
        }
    }

    fun fetchUserById(id: Int) {
        viewModelScope.launch {
            _user.value = repository.getUserById(id)
        }
    }
}
