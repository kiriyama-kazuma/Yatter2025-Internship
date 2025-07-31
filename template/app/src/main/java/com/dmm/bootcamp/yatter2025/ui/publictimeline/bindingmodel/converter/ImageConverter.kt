package com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.converter

import com.dmm.bootcamp.yatter2025.domain.model.Image
import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.ImageBindingModel
import kotlin.collections.map

object ImageConverter {
    fun convertToBindingModel(imageList: List<Image>): List<ImageBindingModel> =
        imageList.map { convertToBindingModel(it) }

    private fun convertToBindingModel(image: Image): ImageBindingModel = ImageBindingModel(
        id = image.id.value,
        type = image.type,
        url = image.url,
        description = image.description,
    )
}