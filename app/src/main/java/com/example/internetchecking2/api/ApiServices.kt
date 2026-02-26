package com.example.internetchecking2.api


import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.HeaderMap
import retrofit2.http.QueryMap
import retrofit2.http.Url

interface ApiServices {

    @GET
    suspend fun get(
        @Url endpoint: String,
        @QueryMap queries: Map<String, @JvmSuppressWildcards Any> = emptyMap(),
        @HeaderMap headers: Map<String, String> = emptyMap()
    ): Response<ResponseBody>

}