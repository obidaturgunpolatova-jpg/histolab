package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.OfflinePin
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.SpecimenCatalog
import com.example.data.TopicLibraryDataPart2
import com.example.model.AppLanguage
import com.example.model.HistologyCategory
import com.example.ui.components.CodePill
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.SpecimenVisual
import com.example.ui.theme.HistoBorder
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoSuccess
import com.example.ui.theme.HistoSuccessContainer
import com.example.ui.theme.HistoTeal
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoWarmWhite

@Composable
fun LearnScreen(
    language: AppLanguage,
    query: String,
    completedTopicIds: Set<String>,
    bookmarkedTopicIds: Set<String> = emptySet(),
    downloadedTopicIds: Set<String> = emptySet(),
    onQueryChange: (String) -> Unit,
    onSelectCategory: (HistologyCategory) -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    val categories = remember(query, language) {
        if (query.isBlank()) {
            HistologyCategory.entries
        } else {
            val q = query.trim().lowercase()
            HistologyCategory.entries.filter { cat ->
                val detail = TopicLibraryDataPart2.findByCategory(cat)
                cat.title.en.lowercase().contains(q) ||
                    cat.title.uz.lowercase().contains(q) ||
                    cat.title.ru.lowercase().contains(q) ||
                    cat.latinTitle.lowercase().contains(q) ||
                    cat.shortSummary.get(language).lowercase().contains(q) ||
                    detail.introduction.get(language).lowercase().contains(q) ||
                    detail.mainCellTypes.any { it.get(language).lowercase().contains(q) }
            }
        }
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Column {
                Text(
                    text = strings.learnTitle,
                    style = MaterialTheme.typography.displaySmall,
                    color = HistoNavy
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = strings.learnSubtitle,
                    style = MaterialTheme.typography.bodyLarge,
                    color = HistoMutedText
                )
                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("learn_search_input"),
                    placeholder = { Text(strings.searchHint) },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Outlined.Search,
                            contentDescription = null,
                            tint = HistoMutedText
                        )
                    },
                    trailingIcon = {
                        if (query.isNotEmpty()) {
                            IconButton(onClick = { onQueryChange("") }) {
                                Icon(
                                    imageVector = Icons.Outlined.Close,
                                    contentDescription = strings.cancel
                                )
                            }
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color.White,
                        unfocusedContainerColor = Color.White,
                        focusedBorderColor = HistoTeal,
                        unfocusedBorderColor = HistoBorder
                    )
                )
            }
        }

        if (categories.isEmpty()) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Box(
                        modifier = Modifier.padding(32.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = strings.searchEmpty,
                            style = MaterialTheme.typography.bodyLarge,
                            color = HistoMutedText
                        )
                    }
                }
            }
        } else {
            items(categories, key = { it.id }) { category ->
                val specimen = SpecimenCatalog.findByCategory(category)
                val completed = completedTopicIds.contains(category.id)
                val bookmarked = bookmarkedTopicIds.contains(category.id)
                val offline = downloadedTopicIds.contains(category.id)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectCategory(category) }
                        .testTag("topic_card_${category.id}"),
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, if (completed) HistoSuccess.copy(alpha = 0.4f) else HistoSoftGray)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(82.dp)
                                .clip(RoundedCornerShape(12.dp))
                        ) {
                            SpecimenVisual(
                                visualType = specimen.visualType,
                                contentDescription = category.title.get(language),
                                contentScale = ContentScale.Crop
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                CodePill(code = category.code)
                                DifficultyBadge(difficulty = specimen.difficulty, language = language)
                                if (completed) {
                                    Surface(shape = CircleShape, color = HistoSuccessContainer) {
                                        Icon(
                                            imageVector = Icons.Outlined.CheckCircle,
                                            contentDescription = strings.completedBadge,
                                            tint = HistoSuccess,
                                            modifier = Modifier.padding(3.dp).size(13.dp)
                                        )
                                    }
                                }
                                if (bookmarked) {
                                    Icon(
                                        imageVector = Icons.Filled.Bookmark,
                                        contentDescription = strings.bookmarkedLabel,
                                        tint = HistoTealDark,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                                if (offline) {
                                    Icon(
                                        imageVector = Icons.Outlined.OfflinePin,
                                        contentDescription = strings.downloadedOffline,
                                        tint = HistoNavy,
                                        modifier = Modifier.size(14.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = category.title.get(language),
                                style = MaterialTheme.typography.titleMedium,
                                color = HistoNavy,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = category.latinTitle,
                                style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                color = HistoTealDark,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = category.shortSummary.get(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = HistoMutedText,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            tint = HistoTealDark,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
            }
        }

        item { Spacer(modifier = Modifier.height(16.dp)) }
    }
}
