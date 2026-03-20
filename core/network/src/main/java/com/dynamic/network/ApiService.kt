package com.dynamic.network

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

import okhttp3.ResponseBody

interface ApiService {
    @GET("flow/{journey}")
    suspend fun getFlow(@Path("journey") journey: String): ResponseBody

    @GET("screen/{id}")
    suspend fun getScreen(@Path("id") id: String): ResponseBody

    @POST("add_note")
    suspend fun saveNote(@Body note: Map<String, String>): Any
}
