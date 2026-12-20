package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.OfflinePin
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.ResourcesData
import com.example.data.SpecimenCatalog
import com.example.data.db.BookmarkEntity
import com.example.data.db.DownloadedModuleEntity
import com.example.data.db.PersonalNoteEntity
import com.example.model.AppLanguage
import com.example.model.HistologyCategory
import com.example.model.ResourceTab
import com.example.ui.components.CodePill
import com.example.ui.components.SampleAttributionPill
import com.example.ui.components.SectionDotHeader
import com.example.ui.components.SpecimenVisual
import com.example.ui.theme.HistoBorder
import com.example.ui.theme.HistoError
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoTeal
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoTealSoft
import com.example.ui.theme.HistoWarmWhite

@Composable
fun ResourcesScreen(
    language: AppLanguage,
    activeTab: ResourceTab,
    notes: List<PersonalNoteEntity>,
    bookmarks: List<BookmarkEntity>,
    downloads: List<DownloadedModuleEntity>,
    onSelectTab: (ResourceTab) -> Unit,
    onSaveNote: (id: String?, title: String, body: String) -> Unit,
    onDeleteNote: (String) -> Unit,
    onToggleBookmark: (String, String) -> Unit,
    onDownloadAll: () -> Unit,
    onOpenTopic: (HistologyCategory) -> Unit,
    onOpenSpecimen: (String) -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = BilingualStrings.of(language)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(HistoWarmWhite)
    ) {
        Column(modifier = Modifier.padding(top = 14.dp, bottom = 6.dp)) {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                Text(strings.resourcesTitle, style = MaterialTheme.typography.displaySmall, color = HistoNavy)
                Spacer(modifier = Modifier.height(4.dp))
                Text(strings.resourcesSubtitle, style = MaterialTheme.typography.bodySmall, color = HistoMutedText)
            }
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(
                contentPadding = PaddingValues(horizontal = 20.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(ResourceTab.entries, key = { it.name }) { tab ->
                    FilterChip(
                        selected = activeTab == tab,
                        onClick = { onSelectTab(tab) },
                        label = { Text(tab.title.get(language), maxLines = 1) },
                        colors = FilterChipDefaults.filterChipColors(selectedContainerColor = HistoNavy, selectedLabelColor = Color.White),
                        modifier = Modifier.testTag("resource_tab_${tab.name.lowercase()}")
                    )
                }
            }
        }

        when (activeTab) {
            ResourceTab.GLOSSARY -> GlossaryTab(language, modifier = Modifier.weight(1f))
            ResourceTab.FLASHCARDS -> FlashcardsTab(language, modifier = Modifier.weight(1f))
            ResourceTab.IMAGE_LIBRARY -> ImageAtlasTab(
                language = language,
                bookmarkedSlideIds = bookmarks.filter { it.itemType == "specimen" }.map { it.itemId }.toSet(),
                onToggleSlideBookmark = { onToggleBookmark("specimen", it) },
                onOpenSpecimen = onOpenSpecimen,
                modifier = Modifier.weight(1f)
            )
            ResourceTab.NOTEBOOK -> NotebookTab(
                language = language,
                notes = notes,
                onSaveNote = onSaveNote,
                onDeleteNote = onDeleteNote,
                modifier = Modifier.weight(1f)
            )
            ResourceTab.SAVED -> SavedAndOfflineTab(
                language = language,
                bookmarks = bookmarks,
                downloads = downloads,
                onDownloadAll = onDownloadAll,
                onOpenTopic = onOpenTopic,
                onOpenSpecimen = onOpenSpecimen,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun GlossaryTab(language: AppLanguage, modifier: Modifier = Modifier) {
    val strings = BilingualStrings.of(language)
    var query by remember { mutableStateOf("") }
    val entries = remember(query, language) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) ResourcesData.glossary
        else ResourcesData.glossary.filter {
            it.term.en.lowercase().contains(q) ||
                it.term.uz.lowercase().contains(q) ||
                it.term.ru.lowercase().contains(q) ||
                it.latinTerm.lowercase().contains(q) ||
                it.definition.get(language).lowercase().contains(q)
        }
    }

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                placeholder = { Text(strings.glossarySearchHint) },
                leadingIcon = { Icon(Icons.Outlined.Search, contentDescription = null) },
                trailingIcon = {
                    if (query.isNotEmpty()) {
                        IconButton(onClick = { query = "" }) { Icon(Icons.Outlined.Close, contentDescription = strings.cancel) }
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().testTag("glossary_search_input")
            )
        }
        items(entries, key = { it.id }) { entry ->
            Surface(shape = RoundedCornerShape(14.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                Column(modifier = Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                        Text(entry.term.get(language), style = MaterialTheme.typography.titleMedium, color = HistoNavy, modifier = Modifier.weight(1f))
                        CodePill(code = entry.category.code, containerColor = HistoTealSoft, contentColor = HistoTealDark)
                    }
                    Text(entry.latinTerm, style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic), color = HistoTealDark)
                    Text(entry.definition.get(language), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                }
            }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun FlashcardsTab(language: AppLanguage, modifier: Modifier = Modifier) {
    val strings = BilingualStrings.of(language)
    val cards = ResourcesData.flashcards
    var index by remember { mutableIntStateOf(0) }
    var flipped by remember(index) { mutableStateOf(false) }
    val card = cards[index.coerceIn(0, cards.lastIndex)]
    val rotation by animateFloatAsState(if (flipped) 180f else 0f, tween(280), label = "cardFlip")

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("${index + 1} / ${cards.size}", style = MaterialTheme.typography.labelLarge, color = HistoNavy)
                CodePill(code = card.category.code, containerColor = HistoTealSoft, contentColor = HistoTealDark)
            }
        }
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(260.dp)
                    .graphicsLayer {
                        rotationY = rotation
                        cameraDistance = 12f * density
                    }
                    .clickable { flipped = !flipped }
                    .testTag("flashcard_surface"),
                shape = RoundedCornerShape(20.dp),
                color = if (rotation <= 90f) HistoNavy else Color.White,
                border = BorderStroke(2.dp, if (rotation <= 90f) HistoNavy else HistoTeal)
            ) {
                Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                    if (rotation <= 90f) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text(card.front.get(language), style = MaterialTheme.typography.headlineSmall, color = Color.White)
                            Text(card.latinTerm, style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic), color = HistoTeal)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(strings.flipCardHint, style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.65f))
                        }
                    } else {
                        Column(
                            modifier = Modifier.graphicsLayer { rotationY = 180f },
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(card.latinTerm, style = MaterialTheme.typography.labelMedium.copy(fontStyle = FontStyle.Italic), color = HistoTealDark)
                            Text(card.back.get(language), style = MaterialTheme.typography.titleLarge, color = HistoNavy)
                        }
                    }
                }
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedButton(
                    onClick = { index = if (index == 0) cards.lastIndex else index - 1 },
                    modifier = Modifier.weight(1f).height(48.dp)
                ) { Text(strings.previousLabel) }
                Button(
                    onClick = { index = (index + 1) % cards.size },
                    modifier = Modifier.weight(1f).height(48.dp).testTag("flashcard_next_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = HistoNavy)
                ) { Text(strings.nextLabel) }
            }
        }
    }
}

@Composable
private fun ImageAtlasTab(
    language: AppLanguage,
    bookmarkedSlideIds: Set<String>,
    onToggleSlideBookmark: (String) -> Unit,
    onOpenSpecimen: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(strings.imageAtlasSubtitle, style = MaterialTheme.typography.bodySmall, color = HistoMutedText)
        }
        items(SpecimenCatalog.specimens, key = { it.id }) { spec ->
            val saved = spec.id in bookmarkedSlideIds
            Surface(
                modifier = Modifier.fillMaxWidth().clickable { onOpenSpecimen(spec.id) },
                shape = RoundedCornerShape(16.dp),
                color = Color.White,
                border = BorderStroke(1.dp, HistoSoftGray)
            ) {
                Column {
                    Box(modifier = Modifier.fillMaxWidth().aspectRatio(16f / 9f).clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))) {
                        SpecimenVisual(spec.visualType, spec.title.get(language), contentScale = ContentScale.Crop)
                        Row(
                            modifier = Modifier.align(Alignment.TopStart).padding(10.dp),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            CodePill(code = spec.code)
                            SampleAttributionPill(text = if (spec.isRenderedMicrograph) strings.micrographBadge else strings.schematicBadge)
                        }
                        IconButton(
                            onClick = { onToggleSlideBookmark(spec.id) },
                            modifier = Modifier.align(Alignment.TopEnd).padding(4.dp)
                        ) {
                            Icon(
                                if (saved) Icons.Filled.Bookmark else Icons.Outlined.BookmarkBorder,
                                contentDescription = if (saved) strings.savedSlideLabel else strings.saveSlideLabel,
                                tint = if (saved) HistoTeal else Color.White
                            )
                        }
                    }
                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                        Text(spec.title.get(language), style = MaterialTheme.typography.titleMedium, color = HistoNavy)
                        Text(spec.latinClassification, style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic), color = HistoTealDark)
                        Text("${spec.stain.get(language)} • ${spec.baseMagnification}", style = MaterialTheme.typography.bodySmall, color = HistoMutedText)
                        Text(spec.licenseInfo.get(language), style = MaterialTheme.typography.labelSmall, color = HistoMutedText)
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun NotebookTab(
    language: AppLanguage,
    notes: List<PersonalNoteEntity>,
    onSaveNote: (id: String?, title: String, body: String) -> Unit,
    onDeleteNote: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    var showEditor by remember { mutableStateOf(false) }
    var editingId by remember { mutableStateOf<String?>(null) }
    var title by remember { mutableStateOf("") }
    var body by remember { mutableStateOf("") }

    if (showEditor) {
        AlertDialog(
            onDismissRequest = { showEditor = false },
            title = { Text(strings.newNoteLabel, color = HistoNavy) },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        placeholder = { Text(strings.noteTitleHint) },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth().testTag("note_title_input")
                    )
                    OutlinedTextField(
                        value = body,
                        onValueChange = { body = it },
                        placeholder = { Text(strings.noteBodyHint) },
                        minLines = 4,
                        modifier = Modifier.fillMaxWidth().testTag("note_body_input")
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (body.isNotBlank()) onSaveNote(editingId, title, body)
                        showEditor = false
                        editingId = null
                        title = ""
                        body = ""
                    },
                    modifier = Modifier.testTag("note_save_btn")
                ) { Text(strings.saveLabel, color = HistoTealDark) }
            },
            dismissButton = {
                TextButton(onClick = { showEditor = false }) { Text(strings.cancel) }
            }
        )
    }

    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(strings.notebookTitle, style = MaterialTheme.typography.titleLarge, color = HistoNavy)
                Button(
                    onClick = { editingId = null; title = ""; body = ""; showEditor = true },
                    colors = ButtonDefaults.buttonColors(containerColor = HistoNavy),
                    modifier = Modifier.testTag("new_note_btn")
                ) {
                    Icon(Icons.Outlined.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(strings.newNoteLabel)
                }
            }
        }
        if (notes.isEmpty()) {
            item {
                Surface(shape = RoundedCornerShape(14.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                    Text(strings.notebookEmpty, style = MaterialTheme.typography.bodyMedium, color = HistoMutedText, modifier = Modifier.padding(20.dp))
                }
            }
        } else {
            items(notes, key = { it.id }) { note ->
                Surface(
                    modifier = Modifier.fillMaxWidth().clickable {
                        editingId = note.id
                        title = note.title
                        body = note.body
                        showEditor = true
                    },
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoBorder)
                ) {
                    Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.Top) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(note.title, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold), color = HistoNavy)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(note.body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                        }
                        IconButton(onClick = { onDeleteNote(note.id) }) {
                            Icon(Icons.Outlined.DeleteOutline, contentDescription = strings.deleteLabel, tint = HistoError)
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}

@Composable
private fun SavedAndOfflineTab(
    language: AppLanguage,
    bookmarks: List<BookmarkEntity>,
    downloads: List<DownloadedModuleEntity>,
    onDownloadAll: () -> Unit,
    onOpenTopic: (HistologyCategory) -> Unit,
    onOpenSpecimen: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 12.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            SectionDotHeader(title = strings.bookmarksSection)
            Spacer(modifier = Modifier.height(8.dp))
            if (bookmarks.isEmpty()) {
                Surface(shape = RoundedCornerShape(14.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                    Text(strings.noBookmarksYet, style = MaterialTheme.typography.bodyMedium, color = HistoMutedText, modifier = Modifier.padding(18.dp))
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    bookmarks.forEach { b ->
                        val label = if (b.itemType == "topic") {
                            HistologyCategory.entries.find { it.id == b.itemId }?.title?.get(language) ?: b.itemId
                        } else {
                            SpecimenCatalog.findById(b.itemId).title.get(language)
                        }
                        Surface(
                            modifier = Modifier.fillMaxWidth().clickable {
                                if (b.itemType == "topic") HistologyCategory.entries.find { it.id == b.itemId }?.let(onOpenTopic)
                                else onOpenSpecimen(b.itemId)
                            },
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, HistoSoftGray)
                        ) {
                            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                                Icon(Icons.Filled.Bookmark, contentDescription = null, tint = HistoTealDark, modifier = Modifier.size(18.dp))
                                Text(label, style = MaterialTheme.typography.bodyMedium, color = HistoNavy)
                            }
                        }
                    }
                }
            }
        }
        item {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Text(strings.offlineSection, style = MaterialTheme.typography.titleLarge, color = HistoNavy, modifier = Modifier.weight(1f))
                OutlinedButton(onClick = onDownloadAll, modifier = Modifier.testTag("download_all_btn")) {
                    Icon(Icons.Outlined.Download, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(strings.downloadAllLabel, maxLines = 1)
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            if (downloads.isEmpty()) {
                Surface(shape = RoundedCornerShape(14.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                    Text(strings.noDownloadsYet, style = MaterialTheme.typography.bodyMedium, color = HistoMutedText, modifier = Modifier.padding(18.dp))
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    downloads.forEach { d ->
                        val cat = HistologyCategory.entries.find { it.id == d.categoryId }
                        Surface(
                            modifier = Modifier.fillMaxWidth().clickable { cat?.let(onOpenTopic) },
                            shape = RoundedCornerShape(12.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, HistoSoftGray)
                        ) {
                            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Outlined.OfflinePin, contentDescription = null, tint = HistoNavy, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(10.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(cat?.title?.get(language) ?: d.categoryId, style = MaterialTheme.typography.bodyMedium, color = HistoNavy)
                                    Text("v${d.contentVersion} • ${d.sizeKb} KB", style = MaterialTheme.typography.labelSmall, color = HistoMutedText)
                                }
                            }
                        }
                    }
                }
            }
        }
        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
