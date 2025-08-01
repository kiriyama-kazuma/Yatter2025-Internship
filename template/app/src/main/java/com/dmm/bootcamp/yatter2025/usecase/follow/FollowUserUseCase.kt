package com.dmm.bootcamp.yatter2025.usecase.follow

import com.dmm.bootcamp.yatter2025.domain.model.Username

interface FollowUserUseCase {
  suspend fun execute(username: Username): FollowUserUseCaseResult
}