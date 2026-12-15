package com.aliothmoon.maafw.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.aliothmoon.maafw.MaaDispatchers
import com.aliothmoon.maafw.theme.MaaDesignTokens
import com.aliothmoon.maafw.util.LauncherApps
import kotlinx.coroutines.withContext

/**
 * 通用目标应用选择器：列出带启动入口的已安装应用，点击后返回包名。
 *
 * 目标应用的包名会写进用户任务（UserTask.packageName），运行时由 MaaFramework 的 StartApp
 * 在虚拟屏里拉起；因此这里不需要知道应用是游戏还是普通工具。
 */
@Composable
fun TargetAppPickerDialog(
    currentPackage: String,
    onDismiss: () -> Unit,
    onSelect: (String) -> Unit,
) {
    val context = LocalContext.current
    var apps by remember { mutableStateOf<List<LauncherApps.App>>(emptyList()) }
    var loading by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf("") }
    var query by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        val result = runCatching {
            withContext(MaaDispatchers.IO) { LauncherApps.load(context) }
        }
        result.onSuccess { apps = it.filterNot { app -> app.packageName == context.packageName } }
        result.onFailure { error = it.message ?: "读取已安装应用失败" }
        loading = false
    }

    val keyword = query.trim()
    val rows = apps.filter {
        keyword.isEmpty() ||
            it.label.contains(keyword, ignoreCase = true) ||
            it.packageName.contains(keyword, ignoreCase = true)
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("选择目标应用") },
        text = {
            Column(modifier = Modifier.fillMaxWidth()) {
                Text(
                    "点应用卡片右侧的“选择”按钮，选中后会作为这个任务的目标应用。",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = MaaDesignTokens.Spacing.sm),
                )
                ITextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = "搜索应用名或包名",
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth(),
                )
                when {
                    loading -> {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = MaaDesignTokens.Spacing.lg),
                            horizontalArrangement = Arrangement.Center,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            CircularProgressIndicator(modifier = Modifier.size(MaaDesignTokens.IconSize.md))
                            Spacer(Modifier.width(MaaDesignTokens.Spacing.md))
                            Text("正在读取应用列表…", style = MaterialTheme.typography.bodyMedium)
                        }
                    }

                    error.isNotBlank() -> {
                        Text(
                            error,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.error,
                            modifier = Modifier.padding(vertical = MaaDesignTokens.Spacing.md),
                        )
                    }

                    rows.isEmpty() -> {
                        Text(
                            if (apps.isEmpty()) "没有找到可启动的应用" else "没有匹配的应用",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.padding(vertical = MaaDesignTokens.Spacing.md),
                        )
                    }

                    else -> {
                        LazyColumn(
                            modifier = Modifier
                                .fillMaxWidth()
                                .heightIn(max = 420.dp)
                                .padding(top = MaaDesignTokens.Spacing.sm),
                        ) {
                            items(rows, key = { it.packageName }) { app ->
                                MaaAppListItem(
                                    label = if (app.packageName == currentPackage) "${app.label}（当前已选）" else app.label,
                                    packageName = app.packageName,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clickable { onSelect(app.packageName) },
                                    trailing = {
                                        Button(
                                            onClick = { onSelect(app.packageName) },
                                            contentPadding = androidx.compose.foundation.layout.PaddingValues(horizontal = 12.dp, vertical = 6.dp),
                                        ) {
                                            Text(if (app.packageName == currentPackage) "已选择" else "选择")
                                        }
                                    },
                                )
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text("取消") }
        },
    )
}
