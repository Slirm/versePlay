package com.example.verseplay.presentation.home

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.verseplay.R
import com.example.verseplay.domain.model.Folder
import com.example.verseplay.utils.bounceClick

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun DrawerContent(
    folders: List<Folder>,
    currentFolderId: Long,
    currentFolderVideoCount: Int,
    onFolderClick: (Long) -> Unit,
    onImportVideoClick: () -> Unit,
    onImportFromGalleryClick: () -> Unit,
    onImportFromDownloadClick: () -> Unit,
    onAddFolderClick: () -> Unit,
    onFolderRenameClick: (Folder) -> Unit,
    onFolderDeleteClick: (Folder) -> Unit,
    onRecentClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    var isImportMenuExpanded by remember { mutableStateOf(false) }

    ModalDrawerSheet(
        drawerContainerColor = MaterialTheme.colorScheme.background,
        modifier = Modifier.width(300.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(start = 20.dp, end = 20.dp, top = 32.dp, bottom = 32.dp)
        ) {
            // User Header (Pinned to top)
            Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 24.dp, start = 8.dp)) {
                Box(
                    modifier = Modifier
                        .size(44.dp)
                        .clip(MaterialTheme.shapes.medium)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(
                                    Color(0xFFFFFFFF),
                                    Color(0xFFEDF5FF),
                                    Color(0xFFD5E7FF)
                                )
                            )
                        )
                        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, MaterialTheme.shapes.medium),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_launcher_foreground),
                        contentDescription = null,
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(2.dp)
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column {
                    Text(
                        "versePlay",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        "超越播放器 · 本地视频库",
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Scrollable Middle Content (Import/Add + Folders)
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
            ) {
                // Action Cards 1: Import & Add Folder
                Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    Box {
                        DrawerActionItem(
                            icon = if (isImportMenuExpanded) Icons.Rounded.AddToPhotos else Icons.Outlined.AddToPhotos,
                            text = "导入视频",
                            selected = isImportMenuExpanded,
                            trailingIcon = if (isImportMenuExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                            onClick = { isImportMenuExpanded = true }
                        )
                        
                        DropdownMenu(
                            expanded = isImportMenuExpanded,
                            onDismissRequest = { isImportMenuExpanded = false },
                            modifier = Modifier
                                .background(MaterialTheme.colorScheme.surface)
                                .width(240.dp),
                            offset = androidx.compose.ui.unit.DpOffset(16.dp, 0.dp)
                        ) {
                            DropdownMenuItem(
                                text = { Text("从文件管理器导入", fontSize = 14.sp) },
                                onClick = { 
                                    isImportMenuExpanded = false
                                    onImportVideoClick() 
                                },
                                leadingIcon = { Icon(Icons.Rounded.FolderOpen, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                            )
                            DropdownMenuItem(
                                text = { Text("从相册导入", fontSize = 14.sp) },
                                onClick = { 
                                    isImportMenuExpanded = false
                                    onImportFromGalleryClick() 
                                },
                                leadingIcon = { Icon(Icons.Rounded.PhotoLibrary, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                            )
                            DropdownMenuItem(
                                text = { Text("从下载文件夹导入", fontSize = 14.sp) },
                                onClick = { 
                                    isImportMenuExpanded = false
                                    onImportFromDownloadClick() 
                                },
                                leadingIcon = { Icon(Icons.Rounded.Download, contentDescription = null, tint = MaterialTheme.colorScheme.primary) }
                            )
                        }
                    }

                    DrawerActionItem(icon = Icons.Outlined.CreateNewFolder, text = "添加文件夹", onClick = onAddFolderClick)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Folders List (Height scales with content because there's no weight)
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(0.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    folders.forEach { folder ->
                        val isSelected = folder.id == currentFolderId
                        var showFolderMenu by remember(folder.id) { mutableStateOf(false) }
                        val rowBg by animateColorAsState(
                            targetValue = if (isSelected) MaterialTheme.colorScheme.primaryContainer else Color.Transparent,
                            animationSpec = tween(180),
                            label = "drawerFolderBg"
                        )
                        val iconTint by animateColorAsState(
                            targetValue = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                            animationSpec = tween(180),
                            label = "drawerFolderIconTint"
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 8.dp)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(MaterialTheme.shapes.medium)
                                    .background(rowBg)
                                    .combinedClickable(
                                        onClick = { onFolderClick(folder.id) },
                                        onLongClick = {
                                            if (!folder.isDefault) {
                                                showFolderMenu = true
                                            }
                                        }
                                    )
                                    .padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                AnimatedContent(
                                    targetState = isSelected,
                                    transitionSpec = {
                                        (fadeIn(tween(160)) + scaleIn(initialScale = 0.85f, animationSpec = tween(160)))
                                            .togetherWith(fadeOut(tween(120)) + scaleOut(targetScale = 0.85f, animationSpec = tween(120)))
                                    },
                                    label = "drawerFolderIcon"
                                ) { active ->
                                    Icon(
                                        imageVector = if (active) Icons.Rounded.Folder else Icons.Outlined.Folder,
                                        contentDescription = null,
                                        tint = iconTint,
                                        modifier = Modifier.size(24.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(16.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = folder.name,
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Medium,
                                        color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer else MaterialTheme.colorScheme.onSurface
                                    )
                                    if (isSelected) {
                                        Text(
                                            "共 $currentFolderVideoCount 部视频",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.primary
                                        )
                                    }
                                }
                                AnimatedVisibility(
                                    visible = isSelected,
                                    enter = scaleIn(spring(dampingRatio = 0.65f, stiffness = 420f)) + fadeIn(tween(150)),
                                    exit = scaleOut(tween(120)) + fadeOut(tween(120))
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Check,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }

                            DropdownMenu(
                                expanded = showFolderMenu,
                                onDismissRequest = { showFolderMenu = false },
                                modifier = Modifier.background(MaterialTheme.colorScheme.surface)
                            ) {
                                DropdownMenuItem(
                                    text = { Text("重命名") },
                                    onClick = {
                                        showFolderMenu = false
                                        onFolderRenameClick(folder)
                                    },
                                    leadingIcon = {
                                        Icon(Icons.Rounded.Edit, contentDescription = null)
                                    }
                                )
                                DropdownMenuItem(
                                    text = { Text("删除") },
                                    onClick = {
                                        showFolderMenu = false
                                        onFolderDeleteClick(folder)
                                    },
                                    leadingIcon = {
                                        Icon(
                                            Icons.Rounded.DeleteOutline,
                                            contentDescription = null,
                                            tint = MaterialTheme.colorScheme.error
                                        )
                                    }
                                )
                            }
                        }
                    }
                }
            }
            } // End of Scrollable Middle Content

            Spacer(modifier = Modifier.height(16.dp))

            // Bottom Actions: Recent Play & Settings (Pinned to bottom)
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = MaterialTheme.shapes.large,
                elevation = CardDefaults.cardElevation(0.dp)
            ) {
                Column(modifier = Modifier.padding(vertical = 8.dp)) {
                    DrawerActionItem(icon = Icons.Outlined.History, text = "最近播放", onClick = onRecentClick)
                    DrawerActionItem(icon = Icons.Outlined.Settings, text = "设置", onClick = onSettingsClick)
                }
            }
        }
    }
}

@Composable
private fun DrawerActionItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    text: String,
    selected: Boolean = false,
    onClick: () -> Unit,
    trailingIcon: androidx.compose.ui.graphics.vector.ImageVector? = null
) {
    val iconTint by animateColorAsState(
        targetValue = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
        animationSpec = tween(160),
        label = "drawerActionTint"
    )
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .bounceClick(scaleDown = 0.96f) { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(24.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Medium,
            color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
            modifier = Modifier.weight(1f)
        )
        if (trailingIcon != null) {
            Icon(
                imageVector = trailingIcon,
                contentDescription = null,
                tint = iconTint,
                modifier = Modifier.size(22.dp)
            )
        }
    }
}
