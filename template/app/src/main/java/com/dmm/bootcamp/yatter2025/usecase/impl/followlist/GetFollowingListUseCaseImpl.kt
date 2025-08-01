package com.dmm.bootcamp.yatter2025.usecase.impl.followlist

import android.accounts.AuthenticatorException
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.domain.service.GetLoginUserService
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowingListUseCase
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowingListUseCaseResult
import retrofit2.HttpException

class GetFollowingListUseCaseImpl(
  private val userRepository: UserRepository,
  private val getLoginUserService: GetLoginUserService,
) : GetFollowingListUseCase {
  override suspend fun execute(username: Username): GetFollowingListUseCaseResult {
    return try {
      val loginUser = getLoginUserService.execute()
        ?: return GetFollowingListUseCaseResult.Failure.NotLoggedIn
      
      val followingList = userRepository.followings(username)
      
      GetFollowingListUseCaseResult.Success(followingList)
    } catch (e: AuthenticatorException) {
      GetFollowingListUseCaseResult.Failure.NotLoggedIn
    } catch (e: HttpException) {
      when (e.code()) {
        404 -> GetFollowingListUseCaseResult.Failure.UserNotFound
        else -> GetFollowingListUseCaseResult.Failure.OtherError(e)
      }
    } catch (e: Exception) {
      GetFollowingListUseCaseResult.Failure.OtherError(e)
    }
  }
}