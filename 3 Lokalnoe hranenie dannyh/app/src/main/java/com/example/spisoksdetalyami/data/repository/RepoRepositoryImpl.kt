package com.example.spisoksdetalyami.data.repository

import com.example.spisoksdetalyami.data.api.GithubApi
import com.example.spisoksdetalyami.domain.model.Repo
import com.example.spisoksdetalyami.domain.repository.RepoRepository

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
                updatedAt = dto.updatedAt.take(10), // только дата без времени
                topics = dto.topics
            )
        }
    }
}