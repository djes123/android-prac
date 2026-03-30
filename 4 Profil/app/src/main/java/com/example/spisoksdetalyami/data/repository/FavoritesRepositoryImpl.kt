package com.example.spisoksdetalyami.data.repository

import com.example.spisoksdetalyami.data.db.RepoDao
import com.example.spisoksdetalyami.data.db.RepoEntity
import com.example.spisoksdetalyami.domain.model.Repo
import com.example.spisoksdetalyami.domain.repository.FavoritesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class FavoritesRepositoryImpl(private val dao: RepoDao) : FavoritesRepository {

    override fun getFavorites(): Flow<List<Repo>> =
        dao.getAllFavorites().map { list -> list.map { it.toDomain() } }

    override suspend fun addFavorite(repo: Repo) = dao.addFavorite(repo.toEntity())

    override suspend fun removeFavorite(repo: Repo) = dao.removeFavorite(repo.toEntity())

    override suspend fun isFavorite(id: Int) = dao.isFavorite(id)

    private fun RepoEntity.toDomain() = Repo(
        id, name, fullName, description, language,
        stars, forks, watchers, isPrivate, ownerName,
        htmlUrl, updatedAt, topics.split(",").filter { it.isNotBlank() }
    )

    private fun Repo.toEntity() = RepoEntity(
        id, name, fullName, description, language,
        stars, forks, watchers, isPrivate, ownerName,
        htmlUrl, updatedAt, topics.joinToString(",")
    )
}