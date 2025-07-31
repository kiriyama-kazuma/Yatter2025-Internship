package com.dmm.bootcamp.yatter2025.infra.domain.converter

import com.dmm.bootcamp.yatter2025.domain.model.Relationship
import com.dmm.bootcamp.yatter2025.domain.model.Username
import com.dmm.bootcamp.yatter2025.infra.api.json.RelationshipJson

object RelationshipConverter {
    fun convertToDomainModel(
        relationshipJson: RelationshipJson,
        targetUsername: Username
    ): Relationship = Relationship(
        target = targetUsername,
        following = relationshipJson.following,
        followedBy = relationshipJson.followedBy,
    )
    
    fun convertToDomainModel(
        relationshipJsonList: List<RelationshipJson>,
        targetUsernameList: List<Username>
    ): List<Relationship> {
        // RelationshipJsonとUsernameのペアリングを行う
        // APIからの順序が保証されていると仮定
        return relationshipJsonList.zip(targetUsernameList) { json, username ->
            convertToDomainModel(json, username)
        }
    }
}