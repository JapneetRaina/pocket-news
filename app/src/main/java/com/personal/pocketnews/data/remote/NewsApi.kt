package com.personal.pocketnews.data.remote

import com.personal.pocketnews.data.model.MainNews
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {

    @GET("top-headlines")
    fun getHeadlines(
        @Query("country") country: String,
        @Query("page") page: Int,
        @Query("pageSize") pageSize: Int
    ): Response<MainNews>


    @GET("top-headlines?apiKey=$API_KEY")
    fun getCategoryHeadlines(
        @Query("country") country: String,
        @Query("category") category : String,
        @Query("pageSize") pageSize: Int,
        @Query("page") page: Int
    ): Response<MainNews>
}
