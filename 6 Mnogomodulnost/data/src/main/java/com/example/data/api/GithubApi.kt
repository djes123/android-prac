package com.example.data.api

import com.example.data.model.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GithubApi {
    @GET("search/repositories")
    suspend fun searchRepos(
        @Query("q") query: String,
        @Query("sort") sort: String,
        @Query("per_page") perPage: Int = 20,
        @Query("page") page: Int = 1
    ): SearchResponse
}