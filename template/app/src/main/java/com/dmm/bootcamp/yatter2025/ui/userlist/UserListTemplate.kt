package com.dmm.bootcamp.yatter2025.ui.userlist

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Divider
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Scaffold
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dmm.bootcamp.yatter2025.ui.theme.Yatter2025Theme
import com.dmm.bootcamp.yatter2025.ui.userlist.bindingmodel.UserListBindingModel

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun UserListTemplate(
    userList: List<UserListBindingModel>,
    isLoading: Boolean,
    isRefreshing: Boolean,
    isError: Boolean,
    listType: UserListType,
    targetUsername: String,
    onClickBack: () -> Unit,
    onRefresh: () -> Unit,
    onClickUser: (String) -> Unit,
) {
    val pullRefreshState = rememberPullRefreshState(isRefreshing, onRefresh)
    
    val title = when (listType) {
        UserListType.FOLLOWING -> "${targetUsername}のフォロー中"
        UserListType.FOLLOWERS -> "${targetUsername}のフォロワー"
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = title) },
                navigationIcon = {
                    IconButton(onClick = onClickBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "戻る"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .pullRefresh(pullRefreshState)
        ) {
            when {
                isLoading && userList.isEmpty() -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                isError -> {
                    Text(
                        text = "エラーが発生しました",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
                userList.isEmpty() -> {
                    val emptyMessage = when (listType) {
                        UserListType.FOLLOWING -> "フォロー中のユーザーがいません"
                        UserListType.FOLLOWERS -> "フォロワーがいません"
                    }
                    Text(
                        text = emptyMessage,
                        modifier = Modifier.align(Alignment.Center),
                        textAlign = TextAlign.Center
                    )
                }
                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(1.dp)
                    ) {
                        items(userList) { user ->
                            UserRow(
                                user = user,
                                onClickUser = onClickUser
                            )
                            Divider(
                                color = Color.LightGray,
                                thickness = 0.5.dp
                            )
                        }
                    }
                }
            }
            
            PullRefreshIndicator(
                refreshing = isRefreshing,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter),
                backgroundColor = MaterialTheme.colors.surface,
                contentColor = MaterialTheme.colors.primary
            )
        }
    }
}

@Composable
private fun UserRow(
    user: UserListBindingModel,
    onClickUser: (String) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClickUser(user.username) }
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Avatar
        AsyncImage(
            model = user.avatar,
            contentDescription = "ユーザーアバター",
            modifier = Modifier
                .size(48.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column(
            modifier = Modifier.weight(1f)
        ) {
            // Display name and username
            Text(
                text = user.displayName ?: user.username,
                style = MaterialTheme.typography.subtitle1,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            
            Text(
                text = "@${user.username}",
                style = MaterialTheme.typography.body2,
                color = Color.Gray,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            
            // Bio
            user.note?.let { note ->
                if (note.isNotBlank()) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = note,
                        style = MaterialTheme.typography.body2,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            // Follow counts
            Row {
                Text(
                    text = "${user.followingCount} フォロー中",
                    style = MaterialTheme.typography.caption,
                    color = Color.Gray
                )
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Text(
                    text = "${user.followerCount} フォロワー",
                    style = MaterialTheme.typography.caption,
                    color = Color.Gray
                )
            }
        }
    }
}

@Preview
@Composable
private fun UserListTemplatePreview() {
    Yatter2025Theme {
        Surface {
            UserListTemplate(
                userList = listOf(
                    UserListBindingModel(
                        id = "1",
                        username = "testuser1",
                        displayName = "テストユーザー1",
                        note = "これはテストユーザー1のプロフィールです。",
                        avatar = null,
                        followingCount = 100,
                        followerCount = 200
                    ),
                    UserListBindingModel(
                        id = "2",
                        username = "testuser2",
                        displayName = "テストユーザー2",
                        note = "これはテストユーザー2のプロフィールです。",
                        avatar = null,
                        followingCount = 50,
                        followerCount = 75
                    )
                ),
                isLoading = false,
                isRefreshing = false,
                isError = false,
                listType = UserListType.FOLLOWING,
                targetUsername = "sampleuser",
                onClickBack = {},
                onRefresh = {},
                onClickUser = {}
            )
        }
    }
}