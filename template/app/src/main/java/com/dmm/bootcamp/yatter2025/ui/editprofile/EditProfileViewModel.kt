package com.dmm.bootcamp.yatter2025.ui.editprofile

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmm.bootcamp.yatter2025.common.navigation.Destination
import com.dmm.bootcamp.yatter2025.common.navigation.PopBackDestination
import com.dmm.bootcamp.yatter2025.domain.repository.UserRepository
import com.dmm.bootcamp.yatter2025.infra.domain.repository.UserRepositoryImpl
import com.dmm.bootcamp.yatter2025.ui.editprofile.bindingmodel.EditProfileBindingModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream

class EditProfileViewModel(
    private val userRepository: UserRepository,
    private val context: Context,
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
    
    fun onAvatarSelected(uri: Uri) {
        _uiState.update { 
            it.copy(
                selectedAvatarUri = uri,
                isUpdateEnabled = true
            ) 
        }
    }
    
    fun onHeaderSelected(uri: Uri) {
        _uiState.update { 
            it.copy(
                selectedHeaderUri = uri,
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
                    val avatarUri = _uiState.value.selectedAvatarUri
                    val headerUri = _uiState.value.selectedHeaderUri
                    
                    // URI からファイルに変換
                    val avatarFile = avatarUri?.let { uriToFile(it, "avatar") }
                    val headerFile = headerUri?.let { uriToFile(it, "header") }
                    
                    // UserRepositoryImpl の updateWithImages メソッドを使用
                    if (userRepository is UserRepositoryImpl) {
                        userRepository.updateWithImages(
                            me = currentUser,
                            newDisplayName = snapBindingModel.displayName.ifBlank { null },
                            newNote = snapBindingModel.note.ifBlank { null },
                            avatarFile = avatarFile,
                            headerFile = headerFile
                        )
                    } else {
                        // フォールバック: テキストのみ更新
                        userRepository.update(
                            me = currentUser,
                            newDisplayName = snapBindingModel.displayName.ifBlank { null },
                            newNote = snapBindingModel.note.ifBlank { null },
                            newAvatar = null,
                            newHeader = null
                        )
                    }
                    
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
    
    private fun uriToFile(uri: Uri, prefix: String): File? {
        return try {
            val inputStream = context.contentResolver.openInputStream(uri)
            val file = File(context.cacheDir, "${prefix}_${System.currentTimeMillis()}.jpg")
            val outputStream = FileOutputStream(file)
            
            inputStream?.copyTo(outputStream)
            inputStream?.close()
            outputStream.close()
            
            file
        } catch (e: Exception) {
            null
        }
    }
}