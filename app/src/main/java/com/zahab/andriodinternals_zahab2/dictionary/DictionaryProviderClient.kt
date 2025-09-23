package com.zahab.andriodinternals_zahab2.dictionary

import android.content.Context
import android.database.Cursor
import androidx.core.net.toUri
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class DictionaryProviderClient(
    private val context: Context
) {
   suspend fun queryWords(searchFor: String? = null): List<Word> {
        return withContext(Dispatchers.IO) {
            context.contentResolver.query(
                WORDS_URI.toUri(),
                null,
                null,
                if (searchFor != null) arrayOf(searchFor) else null,
                null
            )?.use { cursor ->
                parseWords(cursor)
            } ?: emptyList<Word>()
        }
    }

    private fun parseWords(cursor: Cursor): List<Word> {
        val wordIndex = cursor.getColumnIndexOrThrow("word")
        val definitionIndex = cursor.getColumnIndexOrThrow("definition")

        val wordsList = mutableListOf<Word>()
        while (cursor.moveToNext()) {
            val word = cursor.getString(wordIndex)
            val definition = cursor.getString(definitionIndex)

            wordsList.add(
                Word(
                    words = word,
                    definition = definition
                )
            )
        }

        return wordsList
    }


    companion object {
        private const val AUTHORITY = "com.zahab.androidinternals"
        private const val WORDS_URI = "content://$AUTHORITY/words"
    }

}

