package com.example.ainotesummarizer.data.repository

import com.example.ainotesummarizer.data.remote.AiApi
import com.example.ainotesummarizer.data.remote.SummarizeRequest
import com.example.ainotesummarizer.model.SummaryMode

class AiRepository(
    private val aiApi: AiApi
){

    suspend fun generateResult(
        text: String,
        mode: SummaryMode
    ): String{
        val response = aiApi.summarize(
            SummarizeRequest(
                text = text,
                mode = mode.name
            )
        )
        return response.result
    }
}