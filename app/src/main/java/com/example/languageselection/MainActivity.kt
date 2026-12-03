package com.example.languageselection

import android.os.Bundle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.PreviewLightDark
import androidx.core.os.LocaleListCompat
import com.example.languageselection.data.model.Language
import com.example.languageselection.data.repository.LanguageRepository
import com.example.languageselection.ui.LanguageSelectionScreen
import com.example.languageselection.ui.LanguageSelectionScreenContent
import com.example.languageselection.ui.theme.LanguageSelectionTheme
import com.example.languageselection.ui.viewmodel.LanguageViewModel

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Default the selected language to English if not already set.
        if (AppCompatDelegate.getApplicationLocales().isEmpty) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags("en"))
        }

        // Layered architecture: View layer requests ViewModel via its provider API
        val viewModel = LanguageViewModel.provide(this, LanguageRepository())

        enableEdgeToEdge()
        setContent {
            LanguageSelectionTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LanguageSelectionScreen(viewModel = viewModel,
                            modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@PreviewLightDark
@Composable
fun PreviewLanguageSelectionScreen() {
    LanguageSelectionTheme {
        LanguageSelectionScreenContent(
            languages = listOf(
                Language("en", R.string.lang_en),
                Language("es", R.string.lang_es),
                Language("sv", R.string.lang_sv),
                Language("fi", R.string.lang_fi),
                Language("nl", R.string.lang_nl)
            ),
        )
    }
}
