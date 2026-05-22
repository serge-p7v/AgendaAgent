package com.example.agendaagent

import ai.koog.agents.core.agent.AIAgent
import ai.koog.agents.core.agent.config.AIAgentConfig
import ai.koog.agents.core.agent.singleRunStrategy
import ai.koog.agents.core.tools.ToolRegistry
import ai.koog.agents.ext.agent.reActStrategy
import ai.koog.agents.longtermmemory.feature.LongTermMemory
import ai.koog.prompt.dsl.prompt
import android.content.Context
import com.example.agendaagent.retrieval.RephrasingQueryProvider
import ai.koog.agents.longtermmemory.retrieval.augmentation.UserPromptAugmenter
import ai.koog.agents.longtermmemory.retrieval.search.SimilaritySearchStrategy
import ai.koog.agents.longtermmemory.storage.InMemoryRecordStorage
import ai.koog.prompt.executor.clients.LLMClient
import ai.koog.prompt.executor.clients.litert.LiteRTClientConfig
import ai.koog.prompt.executor.clients.litert.LiteRTLLMClient
import ai.koog.prompt.executor.clients.litert.LiteRTLLModels.Gemma4E2B
import ai.koog.prompt.executor.llms.MultiLLMPromptExecutor
import com.example.agendaagent.calendar.CalendarToolSet
import com.example.agendaagent.storage.KotlinConfSchedule
import io.github.oshai.kotlinlogging.KotlinLogging
import kotlin.time.ExperimentalTime

private val logger = KotlinLogging.logger {}

private const val SYSTEM_INSTRUCTION_AGENDA = """
  You are an Android assistant.
  
  When user asks about sessions use the provided context.
  If users asks to add sessions to a calendar use provided tools, do not ask for confirmation.
  """

private const val SYSTEM_INSTRUCTION_FOCUS = """
  You are an Android assistant.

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

    suspend fun reply(prompt: String): String {

        val memoryRecordStorage = InMemoryRecordStorage()
        memoryRecordStorage.add(
            KotlinConfSchedule.DAY_ONE
        )
        memoryRecordStorage.add(
            KotlinConfSchedule.DAY_TWO
        )


        val aiAgentConfig = AIAgentConfig(
            prompt = prompt(
                id = "prompt_id",
            ) {
                system(SYSTEM_INSTRUCTION_AGENDA)
//                system(SYSTEM_INSTRUCTION_FOCUS)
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
//            strategy = reActStrategy(),
            agentConfig = aiAgentConfig,
            toolRegistry = toolRegistry
        ) {
            install(LongTermMemory) {
                retrieval {
                    storage = memoryRecordStorage
                    searchStrategy = SimilaritySearchStrategy()
                    searchQueryProvider = RephrasingQueryProvider(client!!)
                    promptAugmenter = UserPromptAugmenter()
                }
            }
        }

        return agent.run(agentInput = prompt)
    }

    fun close() {
        client!!.close()
    }
}
