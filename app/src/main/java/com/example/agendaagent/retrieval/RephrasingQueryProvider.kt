package com.example.agendaagent.retrieval

import ai.koog.agents.longtermmemory.retrieval.search.SearchQueryProvider
import ai.koog.prompt.Prompt
import ai.koog.prompt.executor.clients.LLMClient
import ai.koog.prompt.executor.clients.litert.LiteRTLLModels
import ai.koog.prompt.message.Message
import kotlinx.coroutines.runBlocking
import kotlin.time.ExperimentalTime

class RephrasingQueryProvider(private val llmClient: LLMClient) : SearchQueryProvider {
    @OptIn(ExperimentalTime::class)
    override fun provide(prompt: Prompt): String? {
        val lastUserMessage = prompt.messages.lastOrNull { it.role == Message.Role.User }?.textContent()

        val newPrompt = Prompt.Companion
            .builder("RephrasingQueryExtractor")
            .user("Extract the name of a person or a product if there is no people names from the following user query: $lastUserMessage")
            .build()

        return runBlocking {
            llmClient.execute(newPrompt, LiteRTLLModels.Gemma4E2B).textContent()
        }
    }
}