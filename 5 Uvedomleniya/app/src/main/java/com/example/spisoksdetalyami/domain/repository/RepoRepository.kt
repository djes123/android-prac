package com.example.spisoksdetalyami.domain.repository

import com.example.spisoksdetalyami.domain.model.Repo

interface RepoRepository {
    suspend fun getRepos(query: String, sort: String): List<Repo>
}