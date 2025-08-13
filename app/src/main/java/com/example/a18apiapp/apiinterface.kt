package com.example.a18apiapp


import retrofit2.Call
import retrofit2.http.GET

interface apiinterface {

    @GET("products")
    fun getPoducta(): Call<MyData>


}