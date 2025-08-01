package com.dmm.bootcamp.yatter2025.usecase.impl.followlist

import android.accounts.AuthenticatorException
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.domain.service.GetLoginUserService
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowersListUseCase
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowersListUseCaseResult
import retrofit2.HttpException

class GetFollowersListUseCaseImpl(
  private val userRepository: UserRepository,
  private val getLoginUserService: GetLoginUserService,
) : GetFollowersListUseCase {
  override suspend fun execute(username: Username): GetFollowersListUseCaseResult {
    return try {
      val loginUser = getLoginUserService.execute()
        ?: return GetFollowersListUseCaseResult.Failure.NotLoggedIn
      
      val followersList = userRepository.followers(username)
      
      GetFollowersListUseCaseResult.Success(followersList)
    } catch (e: AuthenticatorException) {
      GetFollowersListUseCaseResult.Failure.NotLoggedIn
    } catch (e: HttpException) {
      when (e.code()) {
        404 -> GetFollowersListUseCaseResult.Failure.UserNotFound
        else -> GetFollowersListUseCaseResult.Failure.OtherError(e)
      }
    } catch (e: Exception) {
      GetFollowersListUseCaseResult.Failure.OtherError(e)
    }
  }
}