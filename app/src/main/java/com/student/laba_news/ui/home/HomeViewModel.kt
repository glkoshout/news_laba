package com.student.laba_news.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.student.laba_news.domain.model.Article
import com.student.laba_news.domain.repository.NewsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Content(val items: List<Article>, val country: String) : HomeUiState
    data class Error(val message: String, val country: String) : HomeUiState
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val repository: NewsRepository
) : ViewModel() {
    private val _country = MutableStateFlow("us")
    val country: StateFlow<String> = _country.asStateFlow()

    private val _state = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val state: StateFlow<HomeUiState> = _state.asStateFlow()

    init { load() }

    fun setCountry(country: String) {
        _country.value = country
        load()
    }

    fun load() {
        val selectedCountry = _country.value
        _state.value = HomeUiState.Loading
        viewModelScope.launch {
            repository.loadNews(country = selectedCountry).fold(
                onSuccess = { _state.value = HomeUiState.Content(it, selectedCountry) },
                onFailure = { _state.value = HomeUiState.Error(it.message ?: "Ошибка загрузки. Проверь API key/интернет", selectedCountry) }
            )
        }
    }
}
