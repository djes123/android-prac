package com.example.spisoksdetalyami.data.model

import com.google.gson.annotations.SerializedName

data class SearchResponse(
    @SerializedName("items") val items: List<RepoDto>
)

data class RepoDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String,
    @SerializedName("full_name") val fullName: String,
    @SerializedName("description") val description: String?,
    @SerializedName("language") val language: String?,
    @SerializedName("stargazers_count") val stars: Int,
    @SerializedName("forks_count") val forks: Int,
    @SerializedName("watchers_count") val watchers: Int,
    @SerializedName("private") val isPrivate: Boolean,
    @SerializedName("owner") val owner: OwnerDto,
    @SerializedName("html_url") val htmlUrl: String,
    @SerializedName("updated_at") val updatedAt: String,
    @SerializedName("topics") val topics: List<String>
)

data class OwnerDto(
    @SerializedName("login") val login: String
)