package com.dmm.bootcamp.yatter2025.ui.yweetdetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dmm.bootcamp.yatter2025.domain.model.YweetId
import com.dmm.bootcamp.yatter2025.domain.repository.YweetRepository
import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.converter.YweetConverter
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class YweetDetailViewModel(
    private val yweetId: YweetId,
    private val yweetRepository: YweetRepository,
) : ViewModel() {
    
    private val _uiState: MutableStateFlow<YweetDetailUiState> = MutableStateFlow(YweetDetailUiState.empty())
    val uiState: StateFlow<YweetDetailUiState> = _uiState.asStateFlow()
    
    fun onCreate() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isError = false) }
            
            try {
                val yweet = yweetRepository.findById(yweetId)
                if (yweet != null) {
                    val bindingModel = YweetConverter.convertToBindingModel(listOf(yweet)).firstOrNull()
                    _uiState.update { 
                        it.copy(
                            yweet = bindingModel,
                            isLoading = false,
                            isError = false
                        ) 
                    }
                } else {
                    _uiState.update { 
                        it.copy(
                            isLoading = false,
                            isError = true
                        ) 
                    }
                }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        isError = true
                    ) 
                }
            }
        }
    }
} 