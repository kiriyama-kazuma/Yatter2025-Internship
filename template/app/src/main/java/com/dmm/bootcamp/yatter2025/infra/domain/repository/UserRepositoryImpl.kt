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
import okhttp3.RequestBody.Companion.toRequestBody
import retrofit2.HttpException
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
    
    // TODO: avatar と header の実装は将来的に追加
    // 現在はテキストフィールドのみサポート
    
    val userJson = yatterApi.updateCredentials(
      token = tokenProvider.provide(),
      displayName = displayNameBody,
      note = noteBody,
      avatar = null,
      header = null
    )
    
    val updatedUser = UserConverter.convertToDomainModel(userJson)
    // キャッシュを更新
    userCache[me.username] = updatedUser
    updatedUser
  }

  override suspend fun followings(): List<User> {
    TODO("Not yet implemented")
  }

  override suspend fun followers(): List<User> {
    TODO("Not yet implemented")
  }

  override suspend fun follow(me: User, username: Username) {
    TODO("Not yet implemented")
  }

  override suspend fun unfollow(me: User, username: Username) {
    TODO("Not yet implemented")
  }
}