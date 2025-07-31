package com.dmm.bootcamp.yatter2025.ui.editprofile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmm.bootcamp.yatter2025.common.navigation.Destination
import com.dmm.bootcamp.yatter2025.common.navigation.PopBackDestination
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.ui.editprofile.bindingmodel.EditProfileBindingModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class EditProfileViewModel(
    private val userRepository: UserRepository,
) : ViewModel() {
    
    private val _uiState: MutableStateFlow<EditProfileUiState> = MutableStateFlow(EditProfileUiState.empty())
    val uiState: StateFlow<EditProfileUiState> = _uiState.asStateFlow()
    
    private val _destination = MutableStateFlow<Destination?>(null)
    val destination: StateFlow<Destination?> = _destination.asStateFlow()
    
    fun onCreate() {
        viewModelScope.launch {
            try {
                val user = userRepository.findLoginUser(disableCache = false)
                if (user != null) {
                    _uiState.update { 
                        it.copy(
                            editProfileBindingModel = EditProfileBindingModel(
                                displayName = user.displayName ?: "",
                                note = user.note ?: ""
                            )
                        ) 
                    }
                }
            } catch (e: Exception) {
                // エラーハンドリング
            }
        }
    }
    
    fun onChangedDisplayName(displayName: String) {
        _uiState.update { 
            it.copy(
                editProfileBindingModel = it.editProfileBindingModel.copy(displayName = displayName),
                isUpdateEnabled = true
            ) 
        }
    }
    
    fun onChangedNote(note: String) {
        _uiState.update { 
            it.copy(
                editProfileBindingModel = it.editProfileBindingModel.copy(note = note),
                isUpdateEnabled = true
            ) 
        }
    }
    
    fun onClickUpdate() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            try {
                val currentUser = userRepository.findLoginUser(disableCache = false)
                if (currentUser != null) {
                    val snapBindingModel = _uiState.value.editProfileBindingModel
                    userRepository.update(
                        me = currentUser,
                        newDisplayName = snapBindingModel.displayName.ifBlank { null },
                        newNote = snapBindingModel.note.ifBlank { null },
                        newAvatar = null,
                        newHeader = null
                    )
                    
                    _destination.value = PopBackDestination
                }
            } catch (e: Exception) {
                // エラーハンドリング
            } finally {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }
    
    fun onClickCancel() {
        _destination.value = PopBackDestination
    }
    
    fun onCompleteNavigation() {
        _destination.value = null
    }
}