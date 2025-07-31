package com.dmm.bootcamp.yatter2025.infra.api.json

import com.squareup.moshi.Json

data class RelationshipJson(
    @Json(name = "id") val id: Long,
    @Json(name = "following") val following: Boolean,
    @Json(name = "followed_by") val followedBy: Boolean,
)