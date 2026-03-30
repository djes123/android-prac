package com.example.core.repository

import com.example.core.model.Repo

interface RepoRepository {
    suspend fun getRepos(query: String, sort: String): List<Repo>
}