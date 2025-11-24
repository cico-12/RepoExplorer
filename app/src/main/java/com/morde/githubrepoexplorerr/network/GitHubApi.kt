package com.morde.githubrepoexplorerr.network

import com.morde.githubrepoexplorerr.model.RepoInfo
import retrofit2.http.GET
import retrofit2.http.Path

interface GitHubApi {
    @GET("users/{username}/repos")
    suspend fun getUserRepos(
        @Path("username") username: String
    ): List<RepoInfo>
}