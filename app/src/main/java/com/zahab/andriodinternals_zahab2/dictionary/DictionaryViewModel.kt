package com.zahab.andriodinternals_zahab2.dictionary

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class DictionaryViewModel(
    private val dictionaryProviderClient: DictionaryProviderClient
) : ViewModel() {

    private var searchJob: Job? = null
    var searchQuery by mutableStateOf("")
        private set

    var words by mutableStateOf(emptyList<Word>())
        private set

    var cachedWords = emptyList<Word>()
        private set

    init {
        viewModelScope.launch {
           words =  dictionaryProviderClient.queryWords()
            cachedWords = words
        }
    }

    fun onSearchQueryChange(query:String){
        searchQuery = query
        searchJob?.cancel()

        if(query.isBlank()){
            words = cachedWords
            return
        }

        searchJob = viewModelScope.launch {
            delay(500L)
            words = dictionaryProviderClient.queryWords(query)

        }



    }

}