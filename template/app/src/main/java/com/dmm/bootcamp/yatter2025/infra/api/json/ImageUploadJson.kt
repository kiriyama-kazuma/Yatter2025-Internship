package com.dmm.bootcamp.yatter2025.infra.api.json

import com.squareup.moshi.Json

data class ImageUploadJson(
    @Json(name = "image_id") val imageId: Long,
    @Json(name = "image_url") val imageUrl: String,
)