package com.example.data.repository

import com.example.core.model.Repo
import com.example.core.repository.RepoRepository
import com.example.data.api.GithubApi

class RepoRepositoryImpl(private val api: GithubApi) : RepoRepository {

    override suspend fun getRepos(query: String, sort: String): List<Repo> {
        val response = api.searchRepos(query = query, sort = sort)
        return response.items.map { dto ->
            Repo(
                id = dto.id,
                name = dto.name,
                fullName = dto.fullName,
                description = dto.description ?: "No description",
                language = dto.language,
                stars = dto.stars,
                forks = dto.forks,
                watchers = dto.watchers,
                isPrivate = dto.isPrivate,
                ownerName = dto.owner.login,
                htmlUrl = dto.htmlUrl,
                updatedAt = dto.updatedAt.take(10),
                topics = dto.topics
            )
        }
    }
}