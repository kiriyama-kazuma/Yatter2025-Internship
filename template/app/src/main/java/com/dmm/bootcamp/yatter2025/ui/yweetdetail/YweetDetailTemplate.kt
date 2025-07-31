package com.dmm.bootcamp.yatter2025.ui.yweetdetail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.CircularProgressIndicator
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dmm.bootcamp.yatter2025.ui.publictimeline.bindingmodel.YweetBindingModel
import com.dmm.bootcamp.yatter2025.ui.theme.Yatter2025Theme

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun YweetDetailTemplate(
    yweet: YweetBindingModel?,
    isLoading: Boolean,
    isError: Boolean,
    onClickBack: () -> Unit,
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "ツイート詳細")
                },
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
                .padding(paddingValues),
            contentAlignment = Alignment.Center,
        ) {
            when {
                isLoading -> {
                    CircularProgressIndicator()
                }
                isError -> {
                    Text(
                        text = "ツイートの読み込みに失敗しました",
                        style = MaterialTheme.typography.body1
                    )
                }
                yweet != null -> {
                    YweetDetailContent(yweet = yweet)
                }
            }
        }
    }
}

@Composable
private fun YweetDetailContent(yweet: YweetBindingModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // ユーザー情報
        AsyncImage(
            model = yweet.avatar,
            contentDescription = "アバター画像",
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape),
            contentScale = ContentScale.Crop,
        )
        
        Text(
            text = yweet.displayName,
            style = MaterialTheme.typography.h6,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 8.dp)
        )
        
        Text(
            text = "@${yweet.username}",
            style = MaterialTheme.typography.body2,
            color = MaterialTheme.colors.onSurface.copy(alpha = 0.6f)
        )
        
        // ツイート内容
        Text(
            text = yweet.content,
            style = MaterialTheme.typography.body1,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 16.dp)
        )
        
        // 添付画像（もしあれば）
        yweet.attachmentImageList.forEach { image ->
            AsyncImage(
                model = image.url,
                contentDescription = "添付画像",
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp),
                contentScale = ContentScale.Crop,
            )
        }
    }
}

@Preview
@Composable
private fun YweetDetailTemplatePreview() {
    Yatter2025Theme {
        Surface {
            YweetDetailTemplate(
                yweet = YweetBindingModel(
                    id = "id1",
                    displayName = "display name1",
                    username = "username1",
                    avatar = "https://avatars.githubusercontent.com/u/19385268?v=4",
                    content = "これはプレビュー用のツイート内容です。詳細画面での表示を確認するためのサンプルテキストです。",
                    attachmentImageList = listOf()
                ),
                isLoading = false,
                isError = false,
                onClickBack = {},
            )
        }
    }
} 