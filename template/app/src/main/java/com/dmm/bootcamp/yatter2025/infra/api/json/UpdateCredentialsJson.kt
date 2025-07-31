package com.dmm.bootcamp.yatter2025.infra.api.json

import com.squareup.moshi.Json

data class UpdateCredentialsJson(
    @Json(name = "display_name") val displayName: String?,
    @Json(name = "note") val note: String?,
    // multipart/form-dataの場合、avatar, headerは別途処理
)