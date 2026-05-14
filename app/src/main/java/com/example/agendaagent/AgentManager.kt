package com.example.agendaagent

import ai.koog.agents.core.agent.AIAgent
import ai.koog.agents.core.agent.config.AIAgentConfig
import ai.koog.agents.core.agent.singleRunStrategy
import ai.koog.agents.core.annotation.ExperimentalAgentsApi
import ai.koog.agents.core.tools.ToolRegistry
import ai.koog.agents.longtermmemory.feature.LongTermMemory
import ai.koog.agents.longtermmemory.model.MemoryRecord
import ai.koog.agents.longtermmemory.retrieval.SimilaritySearchStrategy
import ai.koog.agents.longtermmemory.storage.InMemoryRecordStorage
import ai.koog.prompt.dsl.prompt
import ai.koog.prompt.executor.clients.LLMClient
import ai.koog.prompt.executor.clients.litert.LiteRTClientConfig
import ai.koog.prompt.executor.clients.litert.LiteRTLLMClient
import ai.koog.prompt.executor.clients.litert.LiteRTLLModels.Gemma4E2B
import android.content.Context
import ai.koog.agents.longtermmemory.retrieval.RephrasingQueryExtractor
import ai.koog.prompt.executor.llms.MultiLLMPromptExecutor
import com.example.agendaagent.calendar.CalendarToolSet
import io.github.oshai.kotlinlogging.KotlinLogging
import kotlin.time.ExperimentalTime

private val logger = KotlinLogging.logger {}

private const val SYSTEM_INSTRUCTION = """
  You are an offline Android focus assistant.

  When the user asks to focus, enter focus mode:
  - Use startFocusMode tool.
  - Infer duration from the user message.
  - If no duration is provided, use 30 minutes.

  Do not ask for confirmation unless the duration is ambiguous.
  """

class AgentManager(private val context: Context) {

    private var client: LLMClient? = null

    @OptIn(ExperimentalTime::class)
    suspend fun initialize() {
        val config = LiteRTClientConfig(
            defaultModel = Gemma4E2B,
            modelsPath = "/data/local/tmp/llm/",
            cacheDir = context.cacheDir.absolutePath,
        )
        client = LiteRTLLMClient(config)
    }

    @OptIn(ExperimentalTime::class, ExperimentalAgentsApi::class)
    suspend fun reply(prompt: String): String {

        val memoryRecordStorage = InMemoryRecordStorage()
        memoryRecordStorage.add(
            listOf(
                MemoryRecord(
                    "May 21 2026, 10:15 – 11:00\n" +
                            "\n" +
                            "\n" +
                            "Bootiful Kotlin\n" +
                            "Introductory and overview\n" +
                            "Backend\n" +
                            "AI\n" +
                            "\n" +
                            "Josh Long\n" +
                            "Josh Long\n" +
                            "\n" +
                            "Spring Developer Advocate\n" +
                            "\n" +
                            "Spring Boot marries Spring's flexibility with conventional, common sense defaults to make application development on the JVM not just fly, but pleasant!\n" +
                            "\n" +
                            "The framework is as clean as it gets, wouldn't it be nice if the language with which you wielded it matched its elegance?\n" +
                            "\n" +
                            "Kotlin, the productivity-focused language from our friends at JetBrains, takes up the productivity slack to make the experience leaner, cleaner and even more pleasant.\n" +
                            "\n" +
                            "The Spring and Kotlin teams have worked hard to make sure that Kotlin and Spring Boot are a first-class experience for all developers trying to get to production, faster and safer.\n" +
                            "\n" +
                            "Come for the Spring and stay for the Bootiful Kotlin.",
                    "Bootiful Kotlin"
                )
            )
        )


        val aiAgentConfig = AIAgentConfig(
            prompt = prompt(
                id = "prompt_id",
            ) {
                system("You are helpful assistant")
            },
            model = Gemma4E2B,
            maxAgentIterations = 100
        )

        val toolRegistry = ToolRegistry {
            tools(CalendarToolSet(context))
//            tools(FocusToolSet(context))
        }

        val agent = AIAgent(
            promptExecutor = MultiLLMPromptExecutor(client!!),
            strategy = singleRunStrategy(),
            agentConfig = aiAgentConfig,
            toolRegistry = toolRegistry
        ) {
            install(LongTermMemory) {
                retrieval {
                    storage = memoryRecordStorage
                    searchStrategy = SimilaritySearchStrategy()
                    queryExtractor = RephrasingQueryExtractor(client!!)
                }
            }
        }

        return agent.run(prompt)
    }

    fun close() {
        client!!.close()
    }
}
