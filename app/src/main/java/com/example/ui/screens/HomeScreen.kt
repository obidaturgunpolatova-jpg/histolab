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
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.AutoStories
import androidx.compose.material.icons.outlined.Biotech
import androidx.compose.material.icons.outlined.CenterFocusStrong
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.SpecimenCatalog
import com.example.model.AppLanguage
import com.example.model.HistologyCategory
import com.example.model.PracticeTab
import com.example.model.ResourceTab
import com.example.model.SpecimenVisualType
import com.example.ui.components.CodePill
import com.example.ui.components.DifficultyBadge
import com.example.ui.components.SampleAttributionPill
import com.example.ui.components.SectionDotHeader
import com.example.ui.components.SpecimenVisual
import com.example.ui.theme.HistoBorder
import com.example.ui.theme.HistoMutedText
import com.example.ui.theme.HistoNavy
import com.example.ui.theme.HistoNavyLight
import com.example.ui.theme.HistoSoftGray
import com.example.ui.theme.HistoSuccess
import com.example.ui.theme.HistoTeal
import com.example.ui.theme.HistoTealDark
import com.example.ui.theme.HistoTealSoft
import com.example.ui.theme.HistoWarmWhite

@Composable
fun HomeScreen(
    language: AppLanguage,
    completedTopicIds: Set<String>,
    onStartLearning: () -> Unit,
    onExploreMicroscope: () -> Unit,
    onOpenTopic: (HistologyCategory) -> Unit,
    onOpenSpecimen: (String) -> Unit,
    onOpenPractice: (PracticeTab) -> Unit,
    onOpenResources: (ResourceTab) -> Unit = {},
    onOpenProgress: () -> Unit,
    modifier: Modifier = Modifier
) {
    val strings = BilingualStrings.of(language)
    val featuredCategories = listOf(
        HistologyCategory.GENERAL_HISTOLOGY,
        HistologyCategory.EPITHELIAL,
        HistologyCategory.CARTILAGE_BONE,
        HistologyCategory.BLOOD,
        HistologyCategory.MUSCLE,
        HistologyCategory.RESPIRATORY_URINARY_ENDOCRINE
    )
    val recentSpecimens = SpecimenCatalog.specimens.filter {
        it.id in listOf("spec_epithelium", "spec_cardiac", "spec_liver", "spec_kidney", "spec_lymph_node")
    }

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(HistoWarmWhite),
        contentPadding = PaddingValues(bottom = 32.dp)
    ) {
        // Editorial Navy Laboratory Hero
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(HistoNavy, HistoNavyLight)
                        )
                    )
                    .padding(horizontal = 20.dp, vertical = 26.dp)
            ) {
                Column {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(7.dp)
                                .clip(CircleShape)
                                .background(HistoTeal)
                        )
                        Text(
                            text = strings.heroEyebrow,
                            style = MaterialTheme.typography.labelSmall,
                            color = HistoTeal
                        )
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    Text(
                        text = strings.heroTitle,
                        style = MaterialTheme.typography.displaySmall,
                        color = HistoWarmWhite
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = strings.heroSubtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        color = HistoWarmWhite.copy(alpha = 0.84f)
                    )

                    Spacer(modifier = Modifier.height(18.dp))

                    // Framed micrograph preview
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .aspectRatio(16f / 7.5f)
                            .clickable { onOpenSpecimen("spec_epithelium") }
                            .testTag("hero_specimen_preview"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, HistoTeal.copy(alpha = 0.45f)),
                        color = Color.White
                    ) {
                        Box(modifier = Modifier.fillMaxSize()) {
                            SpecimenVisual(
                                visualType = SpecimenVisualType.MICROGRAPH_EPITHELIUM,
                                contentDescription = strings.heroTitle,
                                contentScale = ContentScale.Crop
                            )
                            Surface(
                                modifier = Modifier
                                    .align(Alignment.BottomStart)
                                    .padding(10.dp),
                                shape = RoundedCornerShape(8.dp),
                                color = HistoNavy.copy(alpha = 0.88f)
                            ) {
                                val heroSpec = SpecimenCatalog.findById("spec_epithelium")
                                val heroStainShort = when (language) {
                                    AppLanguage.UZ -> "G&E"
                                    AppLanguage.RU -> "Г&Э"
                                    AppLanguage.EN -> "H&E"
                                }
                                Text(
                                    text = "${heroSpec.code} • $heroStainShort • ${heroSpec.baseMagnification}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = HistoWarmWhite,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(18.dp))

                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Button(
                            onClick = onStartLearning,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(52.dp)
                                .testTag("hero_start_learning_btn"),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = HistoTeal,
                                contentColor = Color.White
                            )
                        ) {
                            Text(text = strings.ctaStartLearning, style = MaterialTheme.typography.labelLarge)
                            Spacer(modifier = Modifier.width(8.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                        }

                        OutlinedButton(
                            onClick = onExploreMicroscope,
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(50.dp)
                                .testTag("hero_microscope_btn"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.2.dp, HistoWarmWhite.copy(alpha = 0.45f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = HistoWarmWhite)
                        ) {
                            Icon(Icons.Outlined.Biotech, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(text = strings.ctaExploreMicroscope, style = MaterialTheme.typography.labelLarge)
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = strings.brandTagline,
                        style = MaterialTheme.typography.labelMedium.copy(fontStyle = FontStyle.Italic),
                        color = HistoWarmWhite.copy(alpha = 0.7f)
                    )
                }
            }
        }

        // Intro Card
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 22.dp)) {
                SectionDotHeader(title = strings.introSectionTitle)
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Text(
                        text = strings.introSectionBody,
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }
        }

        // Main Learning Modules (2x4 grid covering all major capabilities)
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                SectionDotHeader(title = strings.featuresSectionTitle)
                Spacer(modifier = Modifier.height(12.dp))

                val features = listOf(
                    Triple(Icons.Outlined.MenuBook, strings.featureLibraryTitle to strings.featureLibraryBody) { onStartLearning() },
                    Triple(Icons.Outlined.Biotech, strings.featureMicroscopeTitle to strings.featureMicroscopeBody) { onExploreMicroscope() },
                    Triple(Icons.Outlined.Search, strings.featureIdentifyTitle to strings.featureIdentifyBody) { onOpenPractice(PracticeTab.IDENTIFY) },
                    Triple(Icons.Outlined.CenterFocusStrong, strings.featureLabelTitle to strings.featureLabelBody) { onOpenPractice(PracticeTab.LABEL) },
                    Triple(Icons.Outlined.Quiz, strings.featureQuizTitle to strings.featureQuizBody) { onOpenPractice(PracticeTab.QUIZ) },
                    Triple(Icons.Outlined.Analytics, strings.featureProgressTitle to strings.featureProgressBody) { onOpenProgress() },
                    Triple(Icons.Outlined.AutoStories, strings.featureGlossaryTitle to strings.featureGlossaryBody) { onOpenResources(ResourceTab.GLOSSARY) },
                    Triple(Icons.Outlined.EditNote, strings.featureNotebookTitle to strings.featureNotebookBody) { onOpenResources(ResourceTab.NOTEBOOK) }
                )

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    features.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            pair.forEach { (icon, copy, action) ->
                                FeatureModuleCard(
                                    icon = icon,
                                    title = copy.first,
                                    body = copy.second,
                                    onClick = action,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }

        // Featured Histology Topics
        item {
            Column(modifier = Modifier.padding(top = 26.dp)) {
                SectionDotHeader(
                    title = strings.featuredTopicsTitle,
                    actionLabel = strings.viewAll,
                    onActionClick = onStartLearning,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Spacer(modifier = Modifier.height(12.dp))

                LazyRow(
                    contentPadding = PaddingValues(horizontal = 20.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(featuredCategories) { category ->
                        val spec = SpecimenCatalog.findByCategory(category)
                        val isDone = completedTopicIds.contains(category.id)
                        Surface(
                            modifier = Modifier
                                .width(220.dp)
                                .clickable { onOpenTopic(category) }
                                .testTag("featured_topic_${category.id}"),
                            shape = RoundedCornerShape(16.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, HistoSoftGray)
                        ) {
                            Column {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(108.dp)
                                        .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
                                ) {
                                    SpecimenVisual(
                                        visualType = spec.visualType,
                                        contentDescription = category.title.get(language),
                                        contentScale = ContentScale.Crop
                                    )
                                    CodePill(
                                        code = category.code,
                                        modifier = Modifier.align(Alignment.TopStart).padding(8.dp)
                                    )
                                    if (isDone) {
                                        Icon(
                                            imageVector = Icons.Outlined.CheckCircle,
                                            contentDescription = strings.completedBadge,
                                            tint = HistoSuccess,
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(8.dp)
                                                .size(22.dp)
                                                .background(Color.White, CircleShape)
                                        )
                                    }
                                }
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = category.title.get(language),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = HistoNavy,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(2.dp))
                                    Text(
                                        text = category.latinTitle,
                                        style = MaterialTheme.typography.bodySmall.copy(fontStyle = FontStyle.Italic),
                                        color = HistoTealDark,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    Text(
                                        text = category.shortSummary.get(language),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = HistoMutedText,
                                        maxLines = 2,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }

        // Slide Library Preview
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 26.dp)) {
                SectionDotHeader(
                    title = strings.recentMaterialsTitle,
                    actionLabel = strings.viewAll,
                    onActionClick = { onOpenResources(ResourceTab.IMAGE_LIBRARY) }
                )
                Spacer(modifier = Modifier.height(12.dp))

                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    recentSpecimens.forEach { spec ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onOpenSpecimen(spec.id) },
                            shape = RoundedCornerShape(14.dp),
                            color = Color.White,
                            border = BorderStroke(1.dp, HistoSoftGray)
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier.size(64.dp).clip(RoundedCornerShape(10.dp))
                                ) {
                                    SpecimenVisual(
                                        visualType = spec.visualType,
                                        contentDescription = spec.title.get(language),
                                        contentScale = ContentScale.Crop
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                                    ) {
                                        CodePill(
                                            code = spec.code,
                                            containerColor = HistoTealSoft,
                                            contentColor = HistoTealDark
                                        )
                                        DifficultyBadge(difficulty = spec.difficulty, language = language)
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = spec.title.get(language),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = HistoNavy,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                    Text(
                                        text = "${spec.stain.get(language)} • ${spec.baseMagnification}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = HistoMutedText,
                                        maxLines = 1
                                    )
                                }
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
            }
        }

        // How HistoLab Works
        item {
            Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                SectionDotHeader(title = strings.howItWorksTitle)
                Spacer(modifier = Modifier.height(12.dp))

                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, HistoSoftGray)
                ) {
                    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        StepRow(title = strings.step1Title, body = strings.step1Body)
                        HorizontalDivider(color = HistoSoftGray)
                        StepRow(title = strings.step2Title, body = strings.step2Body)
                        HorizontalDivider(color = HistoSoftGray)
                        StepRow(title = strings.step3Title, body = strings.step3Body)
                        HorizontalDivider(color = HistoSoftGray)
                        StepRow(title = strings.step4Title, body = strings.step4Body)
                    }
                }
            }
        }

        // Footer with Educational Disclaimer
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 26.dp),
                shape = RoundedCornerShape(16.dp),
                color = HistoSoftGray.copy(alpha = 0.65f),
                border = BorderStroke(1.dp, HistoBorder)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text = "HistoLab",
                            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                            color = HistoNavy
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        SampleAttributionPill(text = strings.sampleContentBadge)
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = strings.footerDisclaimerTitle,
                        style = MaterialTheme.typography.titleSmall,
                        color = HistoNavy
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = strings.footerDisclaimerBody,
                        style = MaterialTheme.typography.bodySmall,
                        color = HistoMutedText
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = strings.localStorageNote,
                        style = MaterialTheme.typography.labelMedium,
                        color = HistoTealDark
                    )
                }
            }
        }
    }
}

@Composable
private fun FeatureModuleCard(
    icon: ImageVector,
    title: String,
    body: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .heightIn(min = 140.dp)
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = Color.White,
        border = BorderStroke(1.dp, HistoSoftGray)
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(14.dp),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(HistoTealSoft),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = HistoTealDark, modifier = Modifier.size(20.dp))
            }
            Column {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = HistoNavy,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = body,
                    style = MaterialTheme.typography.bodySmall,
                    color = HistoMutedText,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun StepRow(title: String, body: String) {
    Column {
        Text(text = title, style = MaterialTheme.typography.titleMedium, color = HistoNavy)
        Spacer(modifier = Modifier.height(3.dp))
        Text(text = body, style = MaterialTheme.typography.bodyMedium, color = HistoMutedText)
    }
}
