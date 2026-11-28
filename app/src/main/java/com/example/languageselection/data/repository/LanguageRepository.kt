package com.example.languageselection.data.repository

import com.example.languageselection.R
import com.example.languageselection.data.model.Language
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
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
    suspend fun getAvailableLanguages(dispatcher: CoroutineDispatcher = Dispatchers.IO):
            List<Language> = withContext(dispatcher){
                // OK to use Dispatchers.IO; data will later be stored in room db

                listOf(
                    Language("en", R.string.lang_en),
                    Language("es", R.string.lang_es),
                    Language("sv", R.string.lang_sv),
                    Language("fi", R.string.lang_fi)
        )
    }
}
