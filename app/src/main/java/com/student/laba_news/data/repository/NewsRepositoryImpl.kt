package com.student.laba_news.data.repository

import com.student.laba_news.data.remote.NewsApi
import com.student.laba_news.domain.model.Article
import com.student.laba_news.domain.repository.NewsRepository
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val newsApi: NewsApi
) : NewsRepository {
    override suspend fun loadNews(country: String, page: Int): Result<List<Article>> = runCatching {
        val top = newsApi.topHeadlines(country = country, page = page).articles

        val articles = if (top.isNotEmpty()) {
            top
        } else {
            val fallback = when (country) {
                "ru" -> "Россия" to "ru"
                "de" -> "Deutschland" to "de"
                "fr" -> "France" to "fr"
                "gb" -> "UK" to "en"
                else -> "Apple" to "en"
            }
            newsApi.everything(query = fallback.first, language = fallback.second, page = page).articles
        }

        articles.map {
            Article(
                title = it.title ?: "Без заголовка",
                source = it.source?.name ?: "Unknown source",
                description = it.description ?: "Описание недоступно",
                url = it.url.orEmpty()
            )
        }
    }
}
