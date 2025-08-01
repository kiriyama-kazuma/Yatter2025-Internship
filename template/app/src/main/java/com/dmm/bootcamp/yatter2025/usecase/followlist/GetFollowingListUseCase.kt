package com.dmm.bootcamp.yatter2025.usecase.followlist

import com.dmm.bootcamp.yatter2025.domain.model.Username

interface GetFollowingListUseCase {
  suspend fun execute(username: Username): GetFollowingListUseCaseResult
}