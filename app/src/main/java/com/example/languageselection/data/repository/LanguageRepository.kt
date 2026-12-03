package com.example.languageselection.data.repository

import com.example.languageselection.R
import com.example.languageselection.data.model.Language
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext

//interface LanguageRepository {
//    fun getAvailableLanguages(): Flow<List<Language>>
//}

//class LanguageRepositoryImpl : LanguageRepository {
//    override fun getAvailableLanguages(): Flow<List<Language>> = flow {
//        val languages = listOf(
//            Language("en", R.string.lang_en),
//            Language("es", R.string.lang_es),
//            Language("sv", R.string.lang_sv),
//            Language("fi", R.string.lang_fi)
//        )
//        emit(languages)
//    }.flowOn(Dispatchers.IO)
//}

class LanguageRepository {

    // suspend modifier is not needed.
    // collect(...) is a suspend function, when invoked, switches to Dispatchers.IO doing the asynchronous work!
    fun getAvailableLanguagesUsingColdFlow(): Flow<List<Language>> = flow {
        val languages = listOf(
            Language("en", R.string.lang_en),
            Language("es", R.string.lang_es),
            Language("sv", R.string.lang_sv),
            Language("fi", R.string.lang_fi),
            Language("nl", R.string.lang_nl),
        )
        emit(languages)
    }.flowOn(Dispatchers.IO)

    suspend fun getAvailableLanguages(dispatcher: CoroutineDispatcher = Dispatchers.IO):
            List<Language> = withContext(dispatcher){
        listOf(
            Language("en", R.string.lang_en),
            Language("es", R.string.lang_es),
            Language("sv", R.string.lang_sv),
            Language("fi", R.string.lang_fi),
            Language("nl", R.string.lang_nl),
        )
    }
}