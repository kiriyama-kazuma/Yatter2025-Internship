package com.dmm.bootcamp.yatter2025.ui.userlist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmm.bootcamp.yatter2025.common.navigation.Destination
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.ui.profile.ProfileDestination
import com.dmm.bootcamp.yatter2025.ui.userlist.bindingmodel.converter.UserListConverter
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowersListUseCase
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowersListUseCaseResult
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowingListUseCase
import com.dmm.bootcamp.yatter2025.usecase.followlist.GetFollowingListUseCaseResult
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class UserListViewModel(
    private val getFollowingListUseCase: GetFollowingListUseCase,
    private val getFollowersListUseCase: GetFollowersListUseCase,
    private val listType: UserListType,
    private val targetUsername: String,
) : ViewModel() {
    
    private val _uiState: MutableStateFlow<UserListUiState> = 
        MutableStateFlow(UserListUiState.empty(listType, targetUsername))
    val uiState: StateFlow<UserListUiState> = _uiState.asStateFlow()
    
    private val _destination = MutableStateFlow<Destination?>(null)
    val destination: StateFlow<Destination?> = _destination.asStateFlow()
    
    fun onCreate() {
        fetchUserList(disableCache = false)
    }
    
    fun onRefresh() {
        fetchUserList(disableCache = true)
    }
    
    private fun fetchUserList(disableCache: Boolean) {
        viewModelScope.launch {
            _uiState.update { 
                it.copy(
                    isLoading = !disableCache, 
                    isRefreshing = disableCache, 
                    isError = false
                ) 
            }
            
            try {
                when (listType) {
                    UserListType.FOLLOWING -> {
                        when (val result = getFollowingListUseCase.execute(Username(targetUsername))) {
                            is GetFollowingListUseCaseResult.Success -> {
                                val bindingModelList = UserListConverter.convertToBindingModel(result.followingList)
                                _uiState.update {
                                    it.copy(
                                        userList = bindingModelList,
                                        isLoading = false,
                                        isRefreshing = false,
                                        isError = false
                                    )
                                }
                            }
                            is GetFollowingListUseCaseResult.Failure -> {
                                _uiState.update {
                                    it.copy(
                                        isLoading = false,
                                        isRefreshing = false,
                                        isError = true
                                    )
                                }
                            }
                        }
                    }
                    UserListType.FOLLOWERS -> {
                        when (val result = getFollowersListUseCase.execute(Username(targetUsername))) {
                            is GetFollowersListUseCaseResult.Success -> {
                                val bindingModelList = UserListConverter.convertToBindingModel(result.followersList)
                                _uiState.update {
                                    it.copy(
                                        userList = bindingModelList,
                                        isLoading = false,
                                        isRefreshing = false,
                                        isError = false
                                    )
                                }
                            }
                            is GetFollowersListUseCaseResult.Failure -> {
                                _uiState.update {
                                    it.copy(
                                        isLoading = false,
                                        isRefreshing = false,
                                        isError = true
                                    )
                                }
                            }
                        }
                    }
                }
            } catch (e: Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        isRefreshing = false,
                        isError = true
                    )
                }
            }
        }
    }
    
    fun onClickUser(username: String) {
        _destination.value = ProfileDestination(username)
    }
    
    fun onCompleteNavigation() {
        _destination.value = null
    }
}