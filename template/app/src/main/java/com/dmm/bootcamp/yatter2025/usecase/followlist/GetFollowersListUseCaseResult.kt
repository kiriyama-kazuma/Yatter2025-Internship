package com.dmm.bootcamp.yatter2025.usecase.followlist

import com.dmm.bootcamp.yatter2025.domain.model.User

sealed interface GetFollowersListUseCaseResult {
  data class Success(val followersList: List<User>) : GetFollowersListUseCaseResult
  
  sealed interface Failure : GetFollowersListUseCaseResult {
    object NotLoggedIn : Failure
    object UserNotFound : Failure
    data class OtherError(val throwable: Throwable) : Failure
  }
}