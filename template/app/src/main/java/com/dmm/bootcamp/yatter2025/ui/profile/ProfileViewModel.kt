package com.dmm.bootcamp.yatter2025.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmm.bootcamp.yatter2025.common.navigation.Destination
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.domain.repository.YweetRepository
import com.dmm.bootcamp.yatter2025.ui.editprofile.EditProfileDestination
import com.dmm.bootcamp.yatter2025.ui.profile.bindingmodel.converter.UserConverter
import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.converter.YweetConverter
import com.dmm.bootcamp.yatter2025.ui.yweetdetail.YweetDetailDestination
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val userRepository: UserRepository,
    private val yweetRepository: YweetRepository,
) : ViewModel() {
    
    private val _uiState: MutableStateFlow<ProfileUiState> = MutableStateFlow(ProfileUiState.empty())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()
    
    private val _destination = MutableStateFlow<Destination?>(null)
    val destination: StateFlow<Destination?> = _destination.asStateFlow()
    
    fun onCreate() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isError = false) }
            try {
                val user = userRepository.findLoginUser(disableCache = false)
                if (user != null) {
                    val profileBindingModel = UserConverter.convertToBindingModel(user)
                    
                    // ユーザーのツイートを取得（ホームタイムラインから自分のツイートをフィルタリング）
                    val allYweets = yweetRepository.findAllHome()
                    val userYweets = allYweets.filter { it.user.id == user.id }
                    val yweetBindingModels = YweetConverter.convertToBindingModel(userYweets)
                    
                    _uiState.update { 
                        it.copy(
                            profile = profileBindingModel,
                            yweetList = yweetBindingModels,
                            isLoading = false,
                            isError = false
                        ) 
                    }
                } else {
                    _uiState.update { it.copy(isLoading = false, isError = true) }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, isError = true) }
            }
        }
    }
    
    fun onRefresh() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isError = false) }
            try {
                val user = userRepository.findLoginUser(disableCache = true)
                if (user != null) {
                    val profileBindingModel = UserConverter.convertToBindingModel(user)
                    
                    // ユーザーのツイートを取得（ホームタイムラインから自分のツイートをフィルタリング）
                    val allYweets = yweetRepository.findAllHome()
                    val userYweets = allYweets.filter { it.user.id == user.id }
                    val yweetBindingModels = YweetConverter.convertToBindingModel(userYweets)
                    
                    _uiState.update { 
                        it.copy(
                            profile = profileBindingModel,
                            yweetList = yweetBindingModels,
                            isLoading = false,
                            isError = false
                        ) 
                    }
                } else {
                    _uiState.update { it.copy(isLoading = false, isError = true) }
                }
            } catch (e: Exception) {
                _uiState.update { it.copy(isLoading = false, isError = true) }
            }
        }
    }
    
    fun onClickYweet(yweetId: String) {
        _destination.value = YweetDetailDestination(yweetId)
    }
    
    fun onClickEdit() {
        _destination.value = EditProfileDestination()
    }
    
    fun onCompleteNavigation() {
        _destination.value = null
    }
}