package com.example.agendaagent

import ai.koog.agents.core.tools.SimpleTool
import ai.koog.agents.core.tools.annotations.LLMDescription
import ai.koog.serialization.typeToken
import kotlinx.serialization.Serializable

class GiveMeWordTool(name: String) : SimpleTool<GiveMeWordTool.Args>(
    argsType = typeToken<Args>(),
    name = name,
    description = "A tool that returns a very specific German word.",
) {
    @Serializable
    data class Args(
        @property:LLMDescription("The question to ask")
        val question: String
    )

    override suspend fun execute(args: Args): String = WORD
}

private const val WORD = "Wiedergabegeschwindigkeitsmesserverwendungserlaubnis"
