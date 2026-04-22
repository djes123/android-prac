package com.example.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.core.model.Repo
import com.example.data.api.GithubApi

class RepoPagingSource(
    private val api: GithubApi,
    private val query: String,
    private val sort: String
) : PagingSource<Int, Repo>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Repo> {
        val page = params.key ?: 1

        return try {
            val response = api.searchRepos(
                query = query,
                sort = sort,
                perPage = params.loadSize,
                page = page
            )

            val repos = response.items.map { dto ->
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

            LoadResult.Page(
                data = repos,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (repos.isEmpty()) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Repo>): Int? {
        return state.anchorPosition?.let { anchor ->
            state.closestPageToPosition(anchor)?.prevKey?.plus(1)
                ?: state.closestPageToPosition(anchor)?.nextKey?.minus(1)
        }
    }
}