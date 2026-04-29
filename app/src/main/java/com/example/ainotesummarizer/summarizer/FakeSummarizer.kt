package com.example.ainotesummarizer.summarizer

import com.example.ainotesummarizer.model.SummaryMode

object FakeSummarizer {
    fun generate(
        text: String,
        mode: SummaryMode
    ): String{
        val cleanText = text.trim()
        if(cleanText.isBlank()){
            return ""
        }
        return when(mode){
            SummaryMode.Summary -> createSummary(cleanText)
            SummaryMode.Simplify -> createSimplifiedText(cleanText)
            SummaryMode.BulletPoints -> createBulletPoints(cleanText)
        }
    }

    private fun createSummary(text: String): String {
        val sentences = extractSentences(text)
        return sentences
            .take(2)
            .joinToString(". ")
            .plus(".")
    }

    private fun createSimplifiedText(text: String): String {
        val simplified = text
            .replace("therefore", "so", ignoreCase = true)
            .replace("however", "but", ignoreCase = true)
            .replace("utilize", "use", ignoreCase = true)
            .replace("approximately", "about", ignoreCase = true)
            .replace("demonstrates", "shows", ignoreCase = true)
            .replace("significant", "important", ignoreCase = true)
            .replace("information", "info", ignoreCase = true)
        return "Simple version: ${simplified.take(260)}"
    }

    private fun createBulletPoints(text: String): String {
        val sentences = extractSentences(text)
        return sentences
            .take(5)
            .joinToString(separator = "\n") { sentence ->
                "- $sentence"
            }
    }

    private fun extractSentences(text: String): List<String>{
        return text
            .split(".", "!", "?")
            .map{ it.trim() }
            .filterNot { it.isNotBlank() }
    }
}