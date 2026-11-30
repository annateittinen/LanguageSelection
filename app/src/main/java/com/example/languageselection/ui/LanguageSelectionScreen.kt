package com.example.languageselection.ui

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.languageselection.R
import com.example.languageselection.data.model.Language
import com.example.languageselection.ui.viewmodel.LanguageViewModel

@Composable
fun LanguageSelectionScreen(viewModel: LanguageViewModel,
                            modifier: Modifier) {
    val languages by viewModel.languages.collectAsStateWithLifecycle()
    val currentLocales = AppCompatDelegate.getApplicationLocales()
    val currentLanguageCode = if (!currentLocales.isEmpty) currentLocales.get(0)?.language else "en"
    val title = stringResource(R.string.greeting)
    val onClick: (Language) -> Unit = { viewModel.selectLanguage(it) }

    Log.d("LanguageSelectionScreen","before reorder: currentLanguageCode=$currentLanguageCode; languages=${languages}")

    val reorderedLanguages = viewModel.reorder(languages.toMutableList())

    Log.d("LanguageSelectionScreen","after reorder: currentLanguageCode=$currentLanguageCode; languages=${languages}")
    Log.d("LanguageSelectionScreen","after reorder: currentLanguageCode=$currentLanguageCode; reorderedLanguages=${reorderedLanguages}")
    Log.d("LanguageSelectionScreen","after reorder: title=$title")

    LanguageSelectionScreenContent(modifier = modifier,
        currentLanguageCode = currentLanguageCode,
        onClick = onClick,
        title = title,
        languages = reorderedLanguages)
}

@Composable
fun LanguageSelectionScreenContent(modifier: Modifier = Modifier,
                                   currentLanguageCode: String? = "en",
                                   onClick: (Language) -> Unit = {},
                                   title: String = stringResource(R.string.greeting),
                                   languages: List<Language> = emptyList(),
                                   ) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(10.dp)
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.headlineSmall,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        LazyColumn {
            items(languages,
                key= {it.code}) { language ->
                LanguageItem(
                    language = language,
                    isSelected = language.code == currentLanguageCode,
                    onClick = onClick
                )
                HorizontalDivider()
            }
        }

        Log.d("LanguageSelectionScreen","Out LanguageSelectionScreen")
    }
}

@Composable
fun LanguageItem(language: Language, isSelected: Boolean, onClick: (Language) -> Unit) {
    Text(
        text = stringResource(language.nameResId),
        modifier = Modifier
            .fillMaxWidth()
            .background(if (isSelected) Color.LightGray else Color.Transparent)
            .clickable(onClick = {onClick(language)})
            .padding(16.dp),
        style = MaterialTheme.typography.bodyLarge
    )
}
