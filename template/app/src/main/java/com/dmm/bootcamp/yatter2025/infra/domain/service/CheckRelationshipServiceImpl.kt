package com.dmm.bootcamp.yatter2025.infra.domain.service

import com.dmm.bootcamp.yatter2025.auth.TokenProvider
import com.dmm.bootcamp.yatter2025.domain.model.Relationship
import com.dmm.bootcamp.yatter2025.domain.model.User
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.domain.service.CheckRelationshipService
import com.dmm.bootcamp.yatter2025.infra.api.YatterApi
import com.dmm.bootcamp.yatter2025.infra.domain.converter.RelationshipConverter
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CheckRelationshipServiceImpl(
    private val yatterApi: YatterApi,
    private val tokenProvider: TokenProvider,
) : CheckRelationshipService {
    override suspend fun execute(
        user: User,
        usernameList: List<Username>
    ): List<Relationship> = withContext(Dispatchers.IO) {
        if (usernameList.isEmpty()) {
            return@withContext emptyList()
        }
        
        // ユーザー名をカンマ区切りの文字列に変換
        val usernameQuery = usernameList.joinToString(",") { it.value }
        
        try {
            val relationshipJsonList = yatterApi.getRelationships(
                token = tokenProvider.provide(),
                username = usernameQuery
            )
            
            RelationshipConverter.convertToDomainModel(relationshipJsonList, usernameList)
        } catch (e: Exception) {
            // エラーが発生した場合は空のリストを返す
            emptyList()
        }
    }
}