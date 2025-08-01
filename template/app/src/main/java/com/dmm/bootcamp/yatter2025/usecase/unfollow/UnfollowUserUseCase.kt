package com.dmm.bootcamp.yatter2025.usecase.unfollow

import com.dmm.bootcamp.yatter2025.domain.model.Username

interface UnfollowUserUseCase {
  suspend fun execute(username: Username): UnfollowUserUseCaseResult
}