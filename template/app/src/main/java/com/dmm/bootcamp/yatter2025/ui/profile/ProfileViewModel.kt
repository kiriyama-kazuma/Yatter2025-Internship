package com.dmm.bootcamp.yatter2025.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmm.bootcamp.yatter2025.common.navigation.Destination
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.domain.repository.YweetRepository
import com.dmm.bootcamp.yatter2025.domain.service.CheckRelationshipService
import com.dmm.bootcamp.yatter2025.domain.service.GetLoginUserService
import com.dmm.bootcamp.yatter2025.ui.editprofile.EditProfileDestination
import com.dmm.bootcamp.yatter2025.ui.profile.bindingmodel.converter.UserConverter
import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.converter.YweetConverter
import com.dmm.bootcamp.yatter2025.ui.userlist.UserListDestination
import com.dmm.bootcamp.yatter2025.ui.userlist.UserListType
import com.dmm.bootcamp.yatter2025.ui.yweetdetail.YweetDetailDestination
import com.dmm.bootcamp.yatter2025.usecase.follow.FollowUserUseCase
import com.dmm.bootcamp.yatter2025.usecase.follow.FollowUserUseCaseResult
import com.dmm.bootcamp.yatter2025.usecase.unfollow.UnfollowUserUseCase
import com.dmm.bootcamp.yatter2025.usecase.unfollow.UnfollowUserUseCaseResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val userRepository: UserRepository,
    private val yweetRepository: YweetRepository,
    private val getLoginUserService: GetLoginUserService,
    private val checkRelationshipService: CheckRelationshipService,
    private val followUserUseCase: FollowUserUseCase,
    private val unfollowUserUseCase: UnfollowUserUseCase,
) : ViewModel() {
    
    private val _uiState: MutableStateFlow<ProfileUiState> = MutableStateFlow(ProfileUiState.empty())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()
    
    private val _destination = MutableStateFlow<Destination?>(null)
    val destination: StateFlow<Destination?> = _destination.asStateFlow()
    
    private var currentUsername: String? = null
    
    fun onCreate(username: String? = null) {
        currentUsername = username
        fetchProfile(disableCache = false)
    }
    
    fun onRefresh() {
        fetchProfile(disableCache = true)
    }
    
    private fun fetchProfile(disableCache: Boolean) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = !disableCache, isRefreshing = disableCache, isError = false) }
            try {
                val targetUser = if (currentUsername != null) {
                    // 他のユーザーのプロフィール
                    userRepository.findByUsername(Username(currentUsername!!), disableCache = disableCache)
                } else {
                    // 自分のプロフィール
                    userRepository.findLoginUser(disableCache = disableCache)
                }

                if (targetUser != null) {
                    val profileBindingModel = UserConverter.convertToBindingModel(targetUser)
                    
                    // ユーザーのツイートを取得（ホームタイムラインから該当ユーザーのツイートをフィルタリング）
                    val allYweets = yweetRepository.findAllHome()
                    val userYweets = allYweets.filter { it.user.id == targetUser.id }
                    val yweetBindingModels = YweetConverter.convertToBindingModel(userYweets)
                    
                    // 自分かどうかを判定
                    val loginUser = getLoginUserService.execute()
                    val isMyProfile = loginUser?.id == targetUser.id
                    
                    // フォロー状態を取得（他人のプロフィールの場合のみ）
                    val isFollowing = if (!isMyProfile && loginUser != null) {
                        val relationships = checkRelationshipService.execute(loginUser, listOf(targetUser.username))
                        relationships.firstOrNull()?.following ?: false
                    } else {
                        false
                    }
                    
                    _uiState.update { 
                        it.copy(
                            profile = profileBindingModel,
                            yweetList = yweetBindingModels,
                            isMyProfile = isMyProfile,
                            isFollowing = isFollowing,
                            isLoading = false,
                            isRefreshing = false,
                            isError = false
                        ) 
                    }
                } else {
                    _uiState.update { it.copy(isLoading = false, isRefreshing = false, isError = true) }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, isRefreshing = false, isError = true) }
            }
        }
    }
    
    fun onClickYweet(yweetId: String) {
        _destination.value = YweetDetailDestination(yweetId)
    }
    
    fun onClickEdit() {
        _destination.value = EditProfileDestination()
    }
    
    fun onClickFollow() {
        viewModelScope.launch {
            val profile = uiState.value.profile ?: return@launch
            _uiState.update { it.copy(isFollowActionLoading = true) }
            
            when (val result = followUserUseCase.execute(Username(profile.username))) {
                is FollowUserUseCaseResult.Success -> {
                    _uiState.update { 
                        it.copy(
                            isFollowing = true,
                            isFollowActionLoading = false
                        ) 
                    }
                }
                is FollowUserUseCaseResult.Failure -> {
                    _uiState.update { it.copy(isFollowActionLoading = false) }
                    // エラーハンドリング（必要に応じてSnackbar等で表示）
                }
            }
        }
    }
    
    fun onClickUnfollow() {
        viewModelScope.launch {
            val profile = uiState.value.profile ?: return@launch
            _uiState.update { it.copy(isFollowActionLoading = true) }
            
            when (val result = unfollowUserUseCase.execute(Username(profile.username))) {
                is UnfollowUserUseCaseResult.Success -> {
                    _uiState.update { 
                        it.copy(
                            isFollowing = false,
                            isFollowActionLoading = false
                        ) 
                    }
                }
                is UnfollowUserUseCaseResult.Failure -> {
                    _uiState.update { it.copy(isFollowActionLoading = false) }
                    // エラーハンドリング（必要に応じてSnackbar等で表示）
                }
            }
        }
    }
    
    fun onClickFollowing() {
        val profile = uiState.value.profile ?: return
        _destination.value = UserListDestination(UserListType.FOLLOWING, profile.username)
    }
    
    fun onClickFollowers() {
        val profile = uiState.value.profile ?: return
        _destination.value = UserListDestination(UserListType.FOLLOWERS, profile.username)
    }
    
    fun onCompleteNavigation() {
        _destination.value = null
    }
}