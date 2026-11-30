package com.example.languageselection.ui.viewmodel

import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelStoreOwner
import androidx.lifecycle.viewModelScope
import com.example.languageselection.data.model.Language
import com.example.languageselection.data.repository.LanguageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LanguageViewModel(private val repository: LanguageRepository) : ViewModel() {

    private val _languages = MutableStateFlow<List<Language>>(emptyList())
    val languages: StateFlow<List<Language>> = _languages.asStateFlow()

    init {
        loadLanguages()
    }

    /**
     * Get the list with the current locale re-ordered as the 1st item.
     */
    private fun loadLanguages() {
        viewModelScope.launch {

            if (_languages.value.isEmpty()) {

                Log.d(TAG, "empty")

                var ml : MutableList<Language> = mutableListOf()

                // option 1: use cold flow; collect(...) is a suspend function doing the asynchronous work!
                repository.getAvailableLanguagesUsingColdFlow().collect {
                    val languageList = it
                    ml = reorder(languageList.toMutableList())
                }

                // option 2: use the suspend function
//                ml = repository.getAvailableLanguages().toMutableList()
//                ml = reorder(ml)

                // update the MutableStateFlow with the re-ordered list
                _languages.update { ml }

            } else {
                val ml = reorder(languages.value.toMutableList())
                _languages.update { ml }
            }
        }
    }

    /**
     * Trigger the system-level configuration change per the language.
     * No-op behavior if the new LocaleListCompat is the same as the currently active one.
     */
    fun selectLanguage(language: Language) {
        val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(language.code)
        AppCompatDelegate.setApplicationLocales(appLocale)

        viewModelScope.launch { loadLanguages() }
    }

    private fun reorder(ml: MutableList<Language>) : MutableList<Language> {

        Log.d(TAG, "reorder ml=$ml")

        // re-order: place the current the system locale at the 1st item in the list
        val currentLocales = AppCompatDelegate.getApplicationLocales()
        val currentLanguageCode = if (!currentLocales.isEmpty) currentLocales.get(0)?.language else "en"
        val i = ml.indexOfFirst {
            it.code == currentLanguageCode
        }
        // move item from index i to position 0
        if (i > 0) {
            val item = ml.removeAt(i)
            ml.add(0, item)
        }
        Log.d(TAG, "i=$i currentLanguageCode=$currentLanguageCode")


        return ml
    }

    companion object {

        const val TAG = "LanguageViewModel"

        // API for the View layer to create the LanguageViewModel,encapsulating ViewModelProvider logic.
        fun provide(owner: ViewModelStoreOwner, repository: LanguageRepository): LanguageViewModel {
            return ViewModelProvider(owner, Factory(repository))[LanguageViewModel::class.java]
        }
    }

    class Factory(private val repository: LanguageRepository) : ViewModelProvider.Factory {
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            if (modelClass.isAssignableFrom(LanguageViewModel::class.java)) {
                @Suppress("UNCHECKED_CAST")
                return LanguageViewModel(repository) as T
            }
            throw IllegalArgumentException("Unknown ViewModel class")
        }
    }
}
