package com.dmm.bootcamp.yatter2025.ui.profile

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
import androidx.compose.material.Button
import androidx.compose.material.Card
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
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dmm.bootcamp.yatter2025.ui.profile.bindingmodel.ProfileBindingModel
import com.dmm.bootcamp.yatter2025.ui.publictimeline.YweetRow
import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.YweetBindingModel
import com.dmm.bootcamp.yatter2025.ui.theme.Yatter2025Theme

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun ProfileTemplate(
    profile: ProfileBindingModel?,
    yweetList: List<YweetBindingModel>,
    isLoading: Boolean,
    isError: Boolean,
    onClickBack: () -> Unit,
    onRefresh: () -> Unit,
    onClickYweet: (String) -> Unit,
    onClickEdit: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "プロフィール") },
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
        ) {
            when {
                isLoading -> {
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
                profile != null -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize()
                    ) {
                        item {
                            ProfileContent(
                                profile = profile,
                                onClickEdit = onClickEdit,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        
                        item {
                            Divider(
                                modifier = Modifier.padding(vertical = 8.dp),
                                color = Color.Gray,
                                thickness = 1.dp
                            )
                        }
                        
                        item {
                            Text(
                                text = "ツイート",
                                style = MaterialTheme.typography.h6,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                            )
                        }
                        
                        if (yweetList.isEmpty()) {
                            item {
                                Text(
                                    text = "ツイートがありません",
                                    style = MaterialTheme.typography.body2,
                                    color = Color.Gray,
                                    modifier = Modifier.padding(16.dp)
                                )
                            }
                        } else {
                            items(yweetList) { yweet ->
                                YweetRow(
                                    yweetBindingModel = yweet,
                                    onClickYweet = onClickYweet
                                )
                                Divider(
                                    color = Color.LightGray,
                                    thickness = 0.5.dp
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileContent(
    profile: ProfileBindingModel,
    onClickEdit: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier.padding(16.dp)
    ) {
        // ヘッダー画像
        profile.header?.let { headerUrl ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
            ) {
                AsyncImage(
                    model = headerUrl,
                    contentDescription = "ヘッダー画像",
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Crop
                )
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // アバター画像
            AsyncImage(
                model = profile.avatar,
                contentDescription = "アバター",
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
            )
            
            Spacer(modifier = Modifier.width(16.dp))
            
            Column(modifier = Modifier.weight(1f)) {
                // 表示名
                Text(
                    text = profile.displayName ?: profile.username,
                    style = MaterialTheme.typography.h6,
                    fontWeight = FontWeight.Bold
                )
                
                // ユーザー名
                Text(
                    text = "@${profile.username}",
                    style = MaterialTheme.typography.body2,
                    color = Color.Gray
                )
            }
            
            // 編集ボタン
            Button(onClick = onClickEdit) {
                Text("編集")
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // プロフィール文
        profile.note?.let { note ->
            if (note.isNotBlank()) {
                Text(
                    text = note,
                    style = MaterialTheme.typography.body1,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
        
        // フォロー情報
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${profile.followingCount}",
                    style = MaterialTheme.typography.h6,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "フォロー中",
                    style = MaterialTheme.typography.body2,
                    color = Color.Gray
                )
            }
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "${profile.followerCount}",
                    style = MaterialTheme.typography.h6,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "フォロワー",
                    style = MaterialTheme.typography.body2,
                    color = Color.Gray
                )
            }
        }
    }
}

@Preview
@Composable
private fun ProfileTemplatePreview() {
    Yatter2025Theme {
        Surface {
            ProfileTemplate(
                profile = ProfileBindingModel(
                    id = "1",
                    username = "testuser",
                    displayName = "テストユーザー",
                    note = "これはテストユーザーのプロフィールです。",
                    avatar = null,
                    header = null,
                    followingCount = 100,
                    followerCount = 200
                ),
                yweetList = emptyList(),
                isLoading = false,
                isError = false,
                onClickBack = {},
                onRefresh = {},
                onClickYweet = {},
                onClickEdit = {}
            )
        }
    }
}