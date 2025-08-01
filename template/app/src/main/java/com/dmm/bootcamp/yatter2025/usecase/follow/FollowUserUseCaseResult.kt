package com.dmm.bootcamp.yatter2025.usecase.follow

sealed interface FollowUserUseCaseResult {
  object Success : FollowUserUseCaseResult
  
  sealed interface Failure : FollowUserUseCaseResult {
    object NotLoggedIn : Failure
    object UserNotFound : Failure
    object AlreadyFollowing : Failure
    data class OtherError(val throwable: Throwable) : Failure
  }
}