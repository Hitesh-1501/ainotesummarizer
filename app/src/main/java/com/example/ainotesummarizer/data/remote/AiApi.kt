package com.example.ainotesummarizer.data.remote

import retrofit2.http.Body
import retrofit2.http.POST

interface AiApi {
    @POST("summarize")
    suspend fun summarize(
        @Body request: SummarizeRequest
    ): SummarizeResponse
}