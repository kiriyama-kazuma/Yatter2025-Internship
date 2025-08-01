package com.dmm.bootcamp.yatter2025.di

import com.dmm.bootcamp.yatter2025.usecase.follow.FollowUserUseCase
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowersListUseCase
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowingListUseCase
import com.dmm.bootcamp.yatter2025.usecase.impl.follow.FollowUserUseCaseImpl
import com.dmm.bootcamp.yatter2025.usecase.impl.followlist.GetFollowersListUseCaseImpl
import com.dmm.bootcamp.yatter2025.usecase.impl.followlist.GetFollowingListUseCaseImpl
import com.dmm.bootcamp.yatter2025.usecase.impl.login.LoginUseCaseImpl
import com.dmm.bootcamp.yatter2025.usecase.impl.post.PostYweetUseCaseImpl
import com.dmm.bootcamp.yatter2025.usecase.impl.register.RegisterUserUseCaseImpl
import com.dmm.bootcamp.yatter2025.usecase.impl.unfollow.UnfollowUserUseCaseImpl
import com.dmm.bootcamp.yatter2025.usecase.login.LoginUseCase
import com.dmm.bootcamp.yatter2025.usecase.post.PostYweetUseCase
import com.dmm.bootcamp.yatter2025.usecase.register.RegisterUserUseCase
import com.dmm.bootcamp.yatter2025.usecase.unfollow.UnfollowUserUseCase
import org.koin.dsl.module

internal val useCaseModule = module {
  factory<PostYweetUseCase> { PostYweetUseCaseImpl(get()) }
  factory<RegisterUserUseCase> { RegisterUserUseCaseImpl(get(), get(), get()) }
  factory<LoginUseCase> { LoginUseCaseImpl(get(), get()) }
  factory<FollowUserUseCase> { FollowUserUseCaseImpl(get(), get()) }
  factory<UnfollowUserUseCase> { UnfollowUserUseCaseImpl(get(), get()) }
  factory<GetFollowingListUseCase> { GetFollowingListUseCaseImpl(get(), get()) }
  factory<GetFollowersListUseCase> { GetFollowersListUseCaseImpl(get(), get()) }
}
