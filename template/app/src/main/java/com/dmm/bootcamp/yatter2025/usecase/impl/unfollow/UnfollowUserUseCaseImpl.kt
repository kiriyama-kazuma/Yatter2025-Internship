package com.dmm.bootcamp.yatter2025.usecase.impl.unfollow

import android.accounts.AuthenticatorException
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.domain.service.GetLoginUserService
import com.dmm.bootcamp.yatter2025.usecase.unfollow.UnfollowUserUseCase
import com.dmm.bootcamp.yatter2025.usecase.unfollow.UnfollowUserUseCaseResult
import retrofit2.HttpException

class UnfollowUserUseCaseImpl(
  private val userRepository: UserRepository,
  private val getLoginUserService: GetLoginUserService,
) : UnfollowUserUseCase {
  override suspend fun execute(username: Username): UnfollowUserUseCaseResult {
    return try {
      val loginUser = getLoginUserService.execute()
        ?: return UnfollowUserUseCaseResult.Failure.NotLoggedIn
      
      userRepository.unfollow(me = loginUser, username = username)
      
      UnfollowUserUseCaseResult.Success
    } catch (e: AuthenticatorException) {
      UnfollowUserUseCaseResult.Failure.NotLoggedIn
    } catch (e: HttpException) {
      when (e.code()) {
        400 -> UnfollowUserUseCaseResult.Failure.NotFollowing
        404 -> UnfollowUserUseCaseResult.Failure.UserNotFound
        else -> UnfollowUserUseCaseResult.Failure.OtherError(e)
      }
    } catch (e: Exception) {
      UnfollowUserUseCaseResult.Failure.OtherError(e)
    }
  }
}