package com.example.drawernavigation.Api

import com.example.drawernavigation.DataModel.RandomUserData
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService{
    @GET("api/")
    suspend fun getUsers(  @Query("results") results: Int = 1): RandomUserData
}