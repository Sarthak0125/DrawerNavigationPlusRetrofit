package com.example.drawernavigation.Repository

import com.example.drawernavigation.Api.RetrofitInstance
import com.example.drawernavigation.DataModel.Result

class UserRepository {
    suspend fun getUsers(): List<Result> =
        RetrofitInstance.apiService.getUsers().results
}