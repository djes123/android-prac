package com.example.spisoksdetalyami.domain.usecase

import com.example.spisoksdetalyami.domain.model.Repo
import com.example.spisoksdetalyami.domain.repository.RepoRepository

class GetReposUseCase(private val repository: RepoRepository) {
    suspend operator fun invoke(query: String, sort: String = "stars"): List<Repo> {
        return repository.getRepos(query = query, sort = sort)
    }
}