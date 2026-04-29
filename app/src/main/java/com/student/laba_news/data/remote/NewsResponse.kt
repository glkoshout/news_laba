package com.student.laba_news.data.remote

import com.squareup.moshi.JsonClass

@JsonClass(generateAdapter = true)
data class NewsResponse(
    val status: String,
    val articles: List<ArticleDto>
)

@JsonClass(generateAdapter = true)
data class ArticleDto(
    val title: String?,
    val description: String?,
    val url: String?,
    val source: SourceDto?
)

@JsonClass(generateAdapter = true)
data class SourceDto(
    val name: String?
)
