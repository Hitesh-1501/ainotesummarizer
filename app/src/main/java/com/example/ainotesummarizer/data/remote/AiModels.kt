package com.example.ainotesummarizer.data.remote

data class SummarizeRequest(
    val text: String,
    val mode: String
)

data class SummarizeResponse(
    val result: String
)