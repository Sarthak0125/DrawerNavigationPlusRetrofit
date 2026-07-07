package com.example.drawernavigation.Composable

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.drawernavigation.ViewModel.UserViewModel

@Composable
fun UserScreen(viewModel: UserViewModel = viewModel()) {

    val users by viewModel.users.collectAsState()

    LazyColumn {
        items(users) { user ->
            Text("${user.name.first} ${user.name.last}")
            Text(user.email)
            Text(user.phone)
        }
    }
}