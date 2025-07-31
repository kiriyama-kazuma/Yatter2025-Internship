package com.dmm.bootcamp.yatter2025.ui.yweetdetail

import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.YweetBindingModel

data class YweetDetailUiState(
    val yweet: YweetBindingModel?,
    val isLoading: Boolean,
    val isError: Boolean,
) {
    companion object {
        fun empty(): YweetDetailUiState = YweetDetailUiState(
            yweet = null,
            isLoading = false,
            isError = false,
        )
    }
} 