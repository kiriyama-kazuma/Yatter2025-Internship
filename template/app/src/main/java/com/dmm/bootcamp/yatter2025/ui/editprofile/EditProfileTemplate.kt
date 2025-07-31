package com.dmm.bootcamp.yatter2025.ui.editprofile

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.IconButton
import androidx.compose.material.OutlinedTextField
import androidx.compose.material.Scaffold
import androidx.compose.material.Surface
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dmm.bootcamp.yatter2025.ui.editprofile.bindingmodel.EditProfileBindingModel
import com.dmm.bootcamp.yatter2025.ui.theme.Yatter2025Theme

@Composable
fun EditProfileTemplate(
    editProfileBindingModel: EditProfileBindingModel,
    isLoading: Boolean,
    isUpdateEnabled: Boolean,
    onChangedDisplayName: (String) -> Unit,
    onChangedNote: (String) -> Unit,
    onClickUpdate: () -> Unit,
    onClickCancel: () -> Unit,
) {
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
                            CircularProgressIndicator()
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
        ) {
            OutlinedTextField(
                value = editProfileBindingModel.displayName,
                onValueChange = onChangedDisplayName,
                label = { Text("表示名") },
                placeholder = { Text("表示名を入力してください") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isLoading
            )
            
            OutlinedTextField(
                value = editProfileBindingModel.note,
                onValueChange = onChangedNote,
                label = { Text("自己紹介") },
                placeholder = { Text("自己紹介を入力してください") },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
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
                isLoading = false,
                isUpdateEnabled = true,
                onChangedDisplayName = {},
                onChangedNote = {},
                onClickUpdate = {},
                onClickCancel = {}
            )
        }
    }
}