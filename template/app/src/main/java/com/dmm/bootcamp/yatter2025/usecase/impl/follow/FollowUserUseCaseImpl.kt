package com.dmm.bootcamp.yatter2025.usecase.impl.follow

import android.accounts.AuthenticatorException
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.domain.service.GetLoginUserService
import com.dmm.bootcamp.yatter2025.usecase.follow.FollowUserUseCase
import com.dmm.bootcamp.yatter2025.usecase.follow.FollowUserUseCaseResult
import retrofit2.HttpException

class FollowUserUseCaseImpl(
  private val userRepository: UserRepository,
  private val getLoginUserService: GetLoginUserService,
) : FollowUserUseCase {
  override suspend fun execute(username: Username): FollowUserUseCaseResult {
    return try {
      val loginUser = getLoginUserService.execute()
        ?: return FollowUserUseCaseResult.Failure.NotLoggedIn
      
      userRepository.follow(me = loginUser, username = username)
      
      FollowUserUseCaseResult.Success
    } catch (e: AuthenticatorException) {
      FollowUserUseCaseResult.Failure.NotLoggedIn
    } catch (e: HttpException) {
      when (e.code()) {
        400 -> FollowUserUseCaseResult.Failure.AlreadyFollowing
        404 -> FollowUserUseCaseResult.Failure.UserNotFound
        else -> FollowUserUseCaseResult.Failure.OtherError(e)
      }
    } catch (e: Exception) {
      FollowUserUseCaseResult.Failure.OtherError(e)
    }
  }
}