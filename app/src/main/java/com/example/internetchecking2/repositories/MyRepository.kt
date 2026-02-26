package com.example.internetchecking2.repositories

import com.example.internetchecking2.api.ApiServices
import com.example.internetchecking2.model.Post
import com.example.internetchecking2.model.PostItem
import com.example.internetchecking2.utils.JsonHelper
import okhttp3.ResponseBody
import retrofit2.Response

import javax.inject.Inject

class MyRepository @Inject constructor(
    private val apiServices: ApiServices
) {

    suspend fun getPosts(endpoint: String): List<PostItem> {
        val response = apiServices.get(endpoint)

        if (response.isSuccessful) {
            response.body()?.let {
                val json = it.string()
                return JsonHelper.fromJson(json)
            }
        }
        return emptyList()
    }
}
