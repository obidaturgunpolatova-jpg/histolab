package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.RadioButtonUnchecked
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.BilingualStrings
import com.example.data.ResourcesData
import com.example.data.UserSettings
import com.example.model.AppLanguage
import com.example.model.HistologyCategory
import com.example.ui.components.SectionDotHeader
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
fun SettingsScreen(
    settings: UserSettings,
    downloadedCount: Int,
    onSelectLanguage: (AppLanguage) -> Unit,
    onUpdateDefaults: (circularOcular: Boolean, showScaleBar: Boolean, showSimNotice: Boolean) -> Unit,
    onClearDownloads: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }
    val strings = BilingualStrings.of(settings.language)

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .background(HistoWarmWhite),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Column {
                Text(strings.settingsTitle, style = MaterialTheme.typography.displaySmall, color = HistoNavy)
                Spacer(modifier = Modifier.height(4.dp))
                Text(strings.settingsSubtitle, style = MaterialTheme.typography.bodyMedium, color = HistoMutedText)
            }
        }

        // Language selector
        item {
            Surface(shape = RoundedCornerShape(16.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionDotHeader(title = strings.languageSettingTitle)
                    AppLanguage.entries.forEach { lang ->
                        val selected = settings.language == lang
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { onSelectLanguage(lang) }
                                .testTag("settings_lang_${lang.code}"),
                            shape = RoundedCornerShape(12.dp),
                            color = if (selected) HistoTealSoft else HistoWarmWhite,
                            border = BorderStroke(1.dp, if (selected) HistoTeal else HistoBorder)
                        ) {
                            Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    if (selected) Icons.Outlined.CheckCircle else Icons.Outlined.RadioButtonUnchecked,
                                    contentDescription = null,
                                    tint = if (selected) HistoTealDark else HistoMutedText,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = "${lang.nativeName} (${lang.label})",
                                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal),
                                    color = HistoNavy
                                )
                            }
                        }
                    }
                }
            }
        }

        // Microscope defaults
        item {
            Surface(shape = RoundedCornerShape(16.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    SectionDotHeader(title = strings.microscopeDefaultsTitle)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(strings.defaultOcularDesc, style = MaterialTheme.typography.bodyMedium, color = HistoNavy, modifier = Modifier.weight(1f).padding(end = 12.dp))
                        Switch(
                            checked = settings.circularOcularDefault,
                            onCheckedChange = { onUpdateDefaults(it, settings.showScaleBarDefault, settings.showSimulationNotice) }
                        )
                    }
                    HorizontalDivider(color = HistoSoftGray)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(strings.defaultScaleBarDesc, style = MaterialTheme.typography.bodyMedium, color = HistoNavy, modifier = Modifier.weight(1f).padding(end = 12.dp))
                        Switch(
                            checked = settings.showScaleBarDefault,
                            onCheckedChange = { onUpdateDefaults(settings.circularOcularDefault, it, settings.showSimulationNotice) }
                        )
                    }
                    HorizontalDivider(color = HistoSoftGray)
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text(strings.showSimNoticeDesc, style = MaterialTheme.typography.bodyMedium, color = HistoNavy, modifier = Modifier.weight(1f).padding(end = 12.dp))
                        Switch(
                            checked = settings.showSimulationNotice,
                            onCheckedChange = { onUpdateDefaults(settings.circularOcularDefault, settings.showScaleBarDefault, it) }
                        )
                    }
                }
            }
        }

        // Offline storage management
        item {
            Surface(shape = RoundedCornerShape(16.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionDotHeader(title = strings.offlineStorageTitle)
                    Text(
                        text = "$downloadedCount / ${HistologyCategory.entries.size}",
                        style = MaterialTheme.typography.headlineMedium,
                        color = HistoNavy
                    )
                    if (downloadedCount > 0) {
                        OutlinedButton(
                            onClick = onClearDownloads,
                            modifier = Modifier.fillMaxWidth().testTag("clear_downloads_btn")
                        ) {
                            Icon(Icons.Outlined.DeleteOutline, contentDescription = null, tint = HistoError, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(strings.clearDownloadsLabel, color = HistoError)
                        }
                    }
                }
            }
        }

        // Scientific References & Disclaimer
        item {
            Surface(shape = RoundedCornerShape(16.dp), color = Color.White, border = BorderStroke(1.dp, HistoSoftGray)) {
                Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    SectionDotHeader(title = strings.aboutReferencesTitle)
                    Text(strings.footerDisclaimerBody, style = MaterialTheme.typography.bodySmall, color = HistoMutedText)
                    HorizontalDivider(color = HistoSoftGray, modifier = Modifier.padding(vertical = 4.dp))
                    ResourcesData.referenceList.forEachIndexed { idx, ref ->
                        Text("[${idx + 1}] $ref", style = MaterialTheme.typography.bodySmall, color = HistoNavy)
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text("HistoLab v2.0.0 — ${strings.localStorageNote}", style = MaterialTheme.typography.labelSmall, color = HistoTealDark)
                }
            }
        }

        item { Spacer(modifier = Modifier.height(20.dp)) }
    }
}
