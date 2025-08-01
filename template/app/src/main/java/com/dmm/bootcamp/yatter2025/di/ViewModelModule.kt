package com.dmm.bootcamp.yatter2025.di

import com.dmm.bootcamp.yatter2025.domain.model.YweetId
import com.dmm.bootcamp.yatter2025.ui.MainViewModel
import com.dmm.bootcamp.yatter2025.ui.editprofile.EditProfileViewModel
import com.dmm.bootcamp.yatter2025.ui.hometimeline.HomeTimelineViewModel
import com.dmm.bootcamp.yatter2025.ui.login.LoginViewModel
import com.dmm.bootcamp.yatter2025.ui.post.PostViewModel
import com.dmm.bootcamp.yatter2025.ui.profile.ProfileViewModel
import com.dmm.bootcamp.yatter2025.ui.publictimeline.PublicTimelineViewModel
import com.dmm.bootcamp.yatter2025.ui.register.RegisterViewModel
import com.dmm.bootcamp.yatter2025.ui.timelinetab.TimelineTabViewModel
import com.dmm.bootcamp.yatter2025.ui.userlist.UserListType
import com.dmm.bootcamp.yatter2025.ui.userlist.UserListViewModel
import com.dmm.bootcamp.yatter2025.ui.yweetdetail.YweetDetailViewModel
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

internal val viewModelModule = module {
  viewModel { MainViewModel(get()) }
  viewModel { HomeTimelineViewModel(get()) }
  viewModel { PublicTimelineViewModel(get()) }
  viewModel { TimelineTabViewModel(get(), get()) }
  viewModel { PostViewModel(get(), get()) }
  viewModel { RegisterViewModel(get()) }
  viewModel { LoginViewModel(get()) }
  viewModel { ProfileViewModel(get(), get(), get(), get(), get(), get()) }
  viewModel { EditProfileViewModel(get(), get()) }
  viewModel { (yweetId: String) -> YweetDetailViewModel(YweetId(yweetId), get()) }
  viewModel { (listType: UserListType, targetUsername: String) -> 
    UserListViewModel(get(), get(), listType, targetUsername) 
  }
}