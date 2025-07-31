package com.dmm.bootcamp.yatter2025.ui.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.ui.profile.bindingmodel.converter.UserConverter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val userRepository: UserRepository,
) : ViewModel() {
    
    private val _uiState: MutableStateFlow<ProfileUiState> = MutableStateFlow(ProfileUiState.empty())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()
    
    fun onCreate() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isError = false) }
            try {
                val user = userRepository.findLoginUser(disableCache = false)
                if (user != null) {
                    val profileBindingModel = UserConverter.convertToBindingModel(user)
                    _uiState.update { 
                        it.copy(
                            profile = profileBindingModel,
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
                    _uiState.update { 
                        it.copy(
                            profile = profileBindingModel,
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
}