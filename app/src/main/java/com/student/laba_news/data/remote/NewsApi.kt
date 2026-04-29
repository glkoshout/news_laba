package com.student.laba_news.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface NewsApi {
    @GET("top-headlines")
    suspend fun topHeadlines(
        @Query("country") country: String = "us",
        @Query("category") category: String = "general",
        @Query("pageSize") pageSize: Int = 20,
        @Query("page") page: Int = 1,
    ): NewsResponse

    @GET("everything")
    suspend fun everything(
        @Query("q") query: String,
        @Query("language") language: String,
        @Query("sortBy") sortBy: String = "publishedAt",
        @Query("pageSize") pageSize: Int = 20,
        @Query("page") page: Int = 1,
    ): NewsResponse
}
