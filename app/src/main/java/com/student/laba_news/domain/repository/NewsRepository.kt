package com.student.laba_news.domain.repository

import com.student.laba_news.domain.model.Article

interface NewsRepository {
    suspend fun loadNews(country: String = "us", page: Int = 1): Result<List<Article>>
}
