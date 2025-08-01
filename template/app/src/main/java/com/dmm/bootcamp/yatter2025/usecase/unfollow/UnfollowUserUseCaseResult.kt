package com.dmm.bootcamp.yatter2025.usecase.unfollow

sealed interface UnfollowUserUseCaseResult {
  object Success : UnfollowUserUseCaseResult
  
  sealed interface Failure : UnfollowUserUseCaseResult {
    object NotLoggedIn : Failure
    object UserNotFound : Failure
    object NotFollowing : Failure
    data class OtherError(val throwable: Throwable) : Failure
  }
}