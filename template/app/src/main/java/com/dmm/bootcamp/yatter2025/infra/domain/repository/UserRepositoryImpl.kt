package com.dmm.bootcamp.yatter2025.infra.domain.repository

import android.util.Log
import com.dmm.bootcamp.yatter2025.auth.TokenProvider
import com.dmm.bootcamp.yatter2025.domain.model.User
import com.dmm.bootcamp.yatter2025.domain.model.Password
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.domain.service.GetLoginUsernameService
import com.dmm.bootcamp.yatter2025.infra.api.YatterApi
import com.dmm.bootcamp.yatter2025.infra.api.json.CreateUserJson
import com.dmm.bootcamp.yatter2025.infra.domain.converter.UserConverter
import com.dmm.bootcamp.yatter2025.infra.pref.LoginUserPreferences
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.MediaType.Companion.toMediaTypeOrNull
import okhttp3.MultipartBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.HttpException
import java.io.File
import java.net.URL

class UserRepositoryImpl(
  private val yatterApi: YatterApi,
  private val getLoginUsernameService: GetLoginUsernameService,
  private val tokenProvider: TokenProvider,
) : UserRepository {
  private val userCache: MutableMap<Username, User> = mutableMapOf()

  override suspend fun create(
    username: Username,
    password: Password
  ): User = withContext(Dispatchers.IO) {
    val userJson = yatterApi.createNewUser(
      CreateUserJson(
        username = username.value,
        password = password.value
      )
    )
    UserConverter.convertToDomainModel(userJson)
  }

  override suspend fun findLoginUser(disableCache: Boolean): User? = withContext(Dispatchers.IO) {
    val username = getLoginUsernameService.execute() ?: return@withContext null
    findByUsername(username = username, disableCache = disableCache)
  }

  override suspend fun findByUsername(
    username: Username,
    disableCache: Boolean,
  ): User? = withContext(Dispatchers.IO) {
    if (!disableCache) {
      userCache[username]?.let {
        // キャッシュに存在する場合はキャッシュを返す
        return@withContext it
      }
    }
    try {
      val userJson = yatterApi.getUserByUsername(username = username.value)
      val user = UserConverter.convertToDomainModel(userJson)
      userCache[username] = user
      return@withContext user
    } catch (e: HttpException) {
      Log.d("UserRepositoryImpl", "HTTP error: ${e.code()} message:${e.message()}")
      null
    } catch (e: Exception) {
      Log.d("UserRepositoryImpl", "Error: ${e.message}")
      null
    }
  }

  override suspend fun update(
    me: User,
    newDisplayName: String?,
    newNote: String?,
    newAvatar: URL?,
    newHeader: URL?
  ): User = withContext(Dispatchers.IO) {
    val displayNameBody = newDisplayName?.toRequestBody()
    val noteBody = newNote?.toRequestBody()
    
    val userJson = yatterApi.updateCredentials(
      token = tokenProvider.provide(),
      displayName = displayNameBody,
      note = noteBody,
      avatar = null, // 現在は未実装
      header = null  // 現在は未実装
    )
    
    val updatedUser = UserConverter.convertToDomainModel(userJson)
    // キャッシュを更新
    userCache[me.username] = updatedUser
    updatedUser
  }

  // 画像ファイルをアップロードしてURLを取得
  suspend fun uploadImage(imageFile: File): String = withContext(Dispatchers.IO) {
    val requestFile = imageFile.asRequestBody("image/*".toMediaTypeOrNull())
    val body = MultipartBody.Part.createFormData("file", imageFile.name, requestFile)
    
    val response = yatterApi.uploadImage(
      token = tokenProvider.provide(),
      file = body
    )
    
    response.imageUrl
  }

  // 画像ファイル付きでプロフィールを更新
  suspend fun updateWithImages(
    me: User,
    newDisplayName: String?,
    newNote: String?,
    avatarFile: File?,
    headerFile: File?
  ): User = withContext(Dispatchers.IO) {
    val displayNameBody = newDisplayName?.toRequestBody()
    val noteBody = newNote?.toRequestBody()
    
    // アバター画像をアップロード
    val avatarPart = avatarFile?.let { file ->
      val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
      MultipartBody.Part.createFormData("avatar", file.name, requestFile)
    }
    
    // ヘッダー画像をアップロード
    val headerPart = headerFile?.let { file ->
      val requestFile = file.asRequestBody("image/*".toMediaTypeOrNull())
      MultipartBody.Part.createFormData("header", file.name, requestFile)
    }
    
    val userJson = yatterApi.updateCredentials(
      token = tokenProvider.provide(),
      displayName = displayNameBody,
      note = noteBody,
      avatar = avatarPart,
      header = headerPart
    )
    
    val updatedUser = UserConverter.convertToDomainModel(userJson)
    // キャッシュを更新
    userCache[me.username] = updatedUser
    updatedUser
  }

  override suspend fun followings(): List<User> = withContext(Dispatchers.IO) {
    try {
      val loginUser = getLoginUsernameService.execute()
        ?: throw IllegalStateException("User not logged in")
      
      val userJsonList = yatterApi.getFollowings(username = loginUser.value)
      userJsonList.map { UserConverter.convertToDomainModel(it) }
    } catch (e: Exception) {
      Log.e("UserRepositoryImpl", "Failed to get followings", e)
      emptyList()
    }
  }

  override suspend fun followers(): List<User> = withContext(Dispatchers.IO) {
    try {
      val loginUser = getLoginUsernameService.execute()
        ?: throw IllegalStateException("User not logged in")
      
      val userJsonList = yatterApi.getFollowers(username = loginUser.value)
      userJsonList.map { UserConverter.convertToDomainModel(it) }
    } catch (e: Exception) {
      Log.e("UserRepositoryImpl", "Failed to get followers", e)
      emptyList()
    }
  }

  override suspend fun follow(me: User, username: Username): Unit = withContext(Dispatchers.IO) {
    try {
      yatterApi.followUser(
        token = tokenProvider.provide(),
        username = username.value
      )
      Log.d("UserRepositoryImpl", "Successfully followed user: ${username.value}")
    } catch (e: Exception) {
      Log.e("UserRepositoryImpl", "Failed to follow user: ${username.value}", e)
      throw e
    }
  }

  override suspend fun unfollow(me: User, username: Username): Unit = withContext(Dispatchers.IO) {
    try {
      yatterApi.unfollowUser(
        token = tokenProvider.provide(),
        username = username.value
      )
      Log.d("UserRepositoryImpl", "Successfully unfollowed user: ${username.value}")
    } catch (e: Exception) {
      Log.e("UserRepositoryImpl", "Failed to unfollow user: ${username.value}", e)
      throw e
    }
  }
}