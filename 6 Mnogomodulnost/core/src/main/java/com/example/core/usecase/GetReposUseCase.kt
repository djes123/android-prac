package com.example.core.usecase

import com.example.core.repository.RepoRepository

class GetReposUseCase(private val repository: RepoRepository) {
    suspend operator fun invoke(query: String, sort: String = "stars") =
        repository.getRepos(query = query, sort = sort)
}