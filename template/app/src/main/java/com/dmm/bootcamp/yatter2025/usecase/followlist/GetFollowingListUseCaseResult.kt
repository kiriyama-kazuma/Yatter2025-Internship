package com.dmm.bootcamp.yatter2025.usecase.followlist

import com.dmm.bootcamp.yatter2025.domain.model.User

sealed interface GetFollowingListUseCaseResult {
  data class Success(val followingList: List<User>) : GetFollowingListUseCaseResult
  
  sealed interface Failure : GetFollowingListUseCaseResult {
    object NotLoggedIn : Failure
    object UserNotFound : Failure
    data class OtherError(val throwable: Throwable) : Failure
  }
}