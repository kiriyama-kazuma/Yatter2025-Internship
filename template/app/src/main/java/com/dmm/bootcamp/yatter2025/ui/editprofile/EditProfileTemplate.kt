package com.dmm.bootcamp.yatter2025.ui.editprofile

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.Button
import androidx.compose.material.Card
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.MaterialTheme
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.dmm.bootcamp.yatter2025.ui.editprofile.bindingmodel.EditProfileBindingModel
import com.dmm.bootcamp.yatter2025.ui.theme.Yatter2025Theme

@Composable
fun EditProfileTemplate(
    editProfileBindingModel: EditProfileBindingModel,
    selectedAvatarUri: Uri?,
    selectedHeaderUri: Uri?,
    isLoading: Boolean,
    isUpdateEnabled: Boolean,
    onChangedDisplayName: (String) -> Unit,
    onChangedNote: (String) -> Unit,
    onAvatarSelected: (Uri) -> Unit,
    onHeaderSelected: (Uri) -> Unit,
    onClickUpdate: () -> Unit,
    onClickCancel: () -> Unit,
) {
    val avatarLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { onAvatarSelected(it) }
    }
    
    val headerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let { onHeaderSelected(it) }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "プロフィール編集") },
                navigationIcon = {
                    IconButton(onClick = onClickCancel) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "キャンセル"
                        )
                    }
                },
                actions = {
                    TextButton(
                        onClick = onClickUpdate,
                        enabled = isUpdateEnabled && !isLoading
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp))
                        } else {
                            Text("保存")
                        }
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // ヘッダー画像選択
            Text(
                text = "ヘッダー画像",
                style = MaterialTheme.typography.subtitle1,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clickable { headerLauncher.launch("image/*") },
                elevation = 4.dp
            ) {
                Box {
                    if (selectedHeaderUri != null) {
                        AsyncImage(
                            model = selectedHeaderUri,
                            contentDescription = "ヘッダー画像",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Box(
                            modifier = Modifier.fillMaxSize(),
                            contentAlignment = Alignment.Center
                        ) {
                            Column(
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "画像を追加",
                                    tint = Color.Gray
                                )
                                Text(
                                    text = "ヘッダー画像を選択",
                                    color = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // アバター画像選択
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "アバター画像",
                    style = MaterialTheme.typography.subtitle1,
                    modifier = Modifier.weight(1f)
                )
                
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .clip(CircleShape)
                        .clickable { avatarLauncher.launch("image/*") }
                ) {
                    if (selectedAvatarUri != null) {
                        AsyncImage(
                            model = selectedAvatarUri,
                            contentDescription = "アバター画像",
                            modifier = Modifier.fillMaxSize(),
                            contentScale = ContentScale.Crop
                        )
                    } else {
                        Card(
                            modifier = Modifier.fillMaxSize(),
                            elevation = 4.dp
                        ) {
                            Box(
                                modifier = Modifier.fillMaxSize(),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Add,
                                    contentDescription = "画像を追加",
                                    tint = Color.Gray
                                )
                            }
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // 表示名入力
            OutlinedTextField(
                value = editProfileBindingModel.displayName,
                onValueChange = onChangedDisplayName,
                label = { Text("表示名") },
                placeholder = { Text("表示名を入力してください") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // 自己紹介入力
            OutlinedTextField(
                value = editProfileBindingModel.note,
                onValueChange = onChangedNote,
                label = { Text("自己紹介") },
                placeholder = { Text("自己紹介を入力してください") },
                modifier = Modifier.fillMaxWidth(),
                maxLines = 5,
                enabled = !isLoading
            )
        }
    }
}

@Preview
@Composable
private fun EditProfileTemplatePreview() {
    Yatter2025Theme {
        Surface {
            EditProfileTemplate(
                editProfileBindingModel = EditProfileBindingModel(
                    displayName = "テストユーザー",
                    note = "これはテストの自己紹介です。"
                ),
                selectedAvatarUri = null,
                selectedHeaderUri = null,
                isLoading = false,
                isUpdateEnabled = true,
                onChangedDisplayName = {},
                onChangedNote = {},
                onAvatarSelected = {},
                onHeaderSelected = {},
                onClickUpdate = {},
                onClickCancel = {}
            )
        }
    }
}