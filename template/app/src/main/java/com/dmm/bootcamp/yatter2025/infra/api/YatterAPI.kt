package com.dmm.bootcamp.yatter2025.infra.api

import com.dmm.bootcamp.yatter2025.infra.api.json.UserJson
import com.dmm.bootcamp.yatter2025.infra.api.json.CreateUserJson
import com.dmm.bootcamp.yatter2025.infra.api.json.ImageUploadJson
import com.dmm.bootcamp.yatter2025.infra.api.json.LoginRequestBodyJson
import com.dmm.bootcamp.yatter2025.infra.api.json.LoginResponseJson
import com.dmm.bootcamp.yatter2025.infra.api.json.PostYweetJson
import com.dmm.bootcamp.yatter2025.infra.api.json.RelationshipJson
import com.dmm.bootcamp.yatter2025.infra.api.json.UpdateCredentialsJson
import com.dmm.bootcamp.yatter2025.infra.api.json.YweetJson
import okhttp3.MultipartBody
import okhttp3.RequestBody
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Path
import retrofit2.http.Query

interface YatterApi {

  @POST("auth/login")
  suspend fun login(
    @Body requestBody: LoginRequestBodyJson,
  ): LoginResponseJson

  @GET("timelines/home")
  suspend fun getHomeTimeline(
    @Header("Authentication") token: String,
    @Query("only_image") onlyImage: Boolean = false,
    @Query("offset") offset: Int = 0,
    @Query("limit") limit: Int = 40
  ): List<YweetJson>

  @GET("timelines/public")
  suspend fun getPublicTimeline(
    @Query("only_image") onlyImage: Boolean = false,
    @Query("offset") offset: Int = 0,
    @Query("limit") limit: Int = 80
  ): List<YweetJson>

  @POST("users")
  suspend fun createNewUser(
    @Body userJson: CreateUserJson
  ): UserJson

  @GET("users/{username}")
  suspend fun getUserByUsername(
    @Path("username") username: String
  ): UserJson

  @GET("users/relationships")
  suspend fun getRelationships(
    @Header("Authentication") token: String,
    @Query("username") username: String
  ): List<RelationshipJson>

  @Multipart
  @POST("images")
  suspend fun uploadImage(
    @Header("Authentication") token: String,
    @Part file: MultipartBody.Part
  ): ImageUploadJson

  @Multipart
  @POST("users/update_credentials")
  suspend fun updateCredentials(
    @Header("Authentication") token: String,
    @Part("display_name") displayName: RequestBody?,
    @Part("note") note: RequestBody?,
    @Part avatar: MultipartBody.Part?,
    @Part header: MultipartBody.Part?
  ): UserJson

  @POST("yweets")
  suspend fun postYweet(
    @Header("Authentication") token: String,
    @Body yweetJson: PostYweetJson
  ): YweetJson

  @GET("yweets/{id}")
  suspend fun getYweetById(
    @Path("id") id: String
  ): YweetJson

  @POST("users/{username}/follow")
  suspend fun followUser(
    @Header("Authentication") token: String,
    @Path("username") username: String
  ): RelationshipJson

  @POST("users/{username}/unfollow")
  suspend fun unfollowUser(
    @Header("Authentication") token: String,
    @Path("username") username: String
  ): RelationshipJson

  @GET("users/{username}/following")
  suspend fun getFollowings(
    @Path("username") username: String,
    @Query("limit") limit: Int = 40
  ): List<UserJson>

  @GET("users/{username}/followers")
  suspend fun getFollowers(
    @Path("username") username: String,
    @Query("offset") offset: Int = 0,
    @Query("limit") limit: Int = 40
  ): List<UserJson>
}