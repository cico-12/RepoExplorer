package com.morde.githubrepoexplorerr.model

import com.google.gson.annotations.SerializedName

data class RepoInfo(
    @SerializedName("name")
    val repoName: String,

    @SerializedName("owner")
    val owner: Owner,

    @SerializedName("description")
    val repoDesc: String?,

    @SerializedName("stargazers_count")
    val repoStars: Int,

    @SerializedName("forks_count")
    val repoForks: Int,

    @SerializedName("open_issues_count")
    val repoOpenIssues: Int,

    @SerializedName("updated_at")
    val repoUpdateDate: String
)

data class Owner(
    @SerializedName("username")
    val repoOwner: String
)
