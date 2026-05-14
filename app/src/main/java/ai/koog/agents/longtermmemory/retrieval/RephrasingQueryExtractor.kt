package ai.koog.agents.longtermmemory.retrieval

import ai.koog.agents.core.annotation.ExperimentalAgentsApi
import ai.koog.prompt.dsl.Prompt
import ai.koog.prompt.executor.clients.LLMClient
import ai.koog.prompt.executor.clients.litert.LiteRTLLModels.Gemma4E2B
import ai.koog.prompt.message.Message
import kotlinx.coroutines.runBlocking
import kotlin.time.ExperimentalTime

@OptIn(ExperimentalAgentsApi::class)
class RephrasingQueryExtractor(private val llmClient: LLMClient) : QueryExtractor {
    @OptIn(ExperimentalTime::class)
    override fun extract(prompt: Prompt): String? {
        val lastUserMessage = prompt.messages.lastOrNull { it.role == Message.Role.User }?.content

        val newPrompt = Prompt
            .builder("RephrasingQueryExtractor")
            .user("Extract the name of a person or a product if there is no people names from the following user query: $lastUserMessage")
            .build()

        val results = runBlocking {
            llmClient.execute(newPrompt, Gemma4E2B).map { it.content }
        }

        return results.first()
    }
}