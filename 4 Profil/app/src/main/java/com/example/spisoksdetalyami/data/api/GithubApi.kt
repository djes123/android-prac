package com.example.spisoksdetalyami.data.api

import com.example.spisoksdetalyami.data.model.SearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface GithubApi {
    @GET("search/repositories")
    suspend fun searchRepos(
        @Query("q") query: String,        // query параметр
        @Query("sort") sort: String,      // настраиваемый параметр
        @Query("per_page") perPage: Int = 20
    ): SearchResponse
}