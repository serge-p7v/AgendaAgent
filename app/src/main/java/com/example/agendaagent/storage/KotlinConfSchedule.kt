package com.example.agendaagent.storage

import ai.koog.agents.longtermmemory.model.MemoryRecord

object KotlinConfSchedule {

    public final val DAY_TWO = listOf<MemoryRecord>(
        MemoryRecord("May 22 2026, 10:15 – 11:00\n" +
                "\n" +
                "\n" +
                "Dissecting Kotlin: 2026\n" +
                "Intermediate\n" +
                "Language and best practices\n" +
                "\n" +
                "Huyen Tue Dao\n" +
                "Huyen Tue Dao\n" +
                "\n" +
                "Software Engineer @ Netflix | Co-host @ Android Faithful\n" +
                "\n" +
                "Kotlin 1.0 launched 10 years ago, and the language continues to rapidly evolve. As developers, whether we use 1.0 features or explore previews, our Kotlin knowledge grows through both experience and study of its features, design, and implementation.\n" +
                "\n" +
                "In this talk, we will explore recent stable and in-preview Kotlin features, review their design and implementation, and consider what they reveal about Kotlin as a language and how they can inspire our everyday Kotlin."),
        MemoryRecord("May 22 2026, 10:15 – 11:00\n" +
                "\n" +
                "\n" +
                "Automate upgrading to Kotlin 2 with OpenRewrite\n" +
                "Intermediate\n" +
                "Extensibility/Tooling\n" +
                "AI\n" +
                "\n" +
                "Rooz SF\n" +
                "Rooz SF\n" +
                "\n" +
                "VP at Moderne\n" +
                "\n" +
                "Jonathan Schneider\n" +
                "Jonathan Schneider\n" +
                "\n" +
                "Co-founder @ Moderne\n" +
                "\n" +
                "OpenRewrite Kotlin 2 support is here! OpenRewrite can automate Kotlin updates by using its open-source refactoring engine to apply pre-built or custom recipes that modify your codebase at scale. These recipes handle dependency upgrades, API changes, and stylistic consistency, reducing manual effort. In this talk we will share how the Moderne and OpenRewrite engineering team's built and enhanced Kotlin2 support and walk you through the new capabilities.\n" +
                "\n" +
                "OpenRewrite works by applying \"recipes\" to the Lossless Semantic Trees (LSTs) that represent your source code. The LSTs capture full type attribution and formatting, allowing for accurate, automated refactoring that respects the original coding style."),
        MemoryRecord("May 22 2026, 10:15 – 11:00\n" +
                "\n" +
                "\n" +
                "Kotlin as a Safety Net: Type-Driven Reliability in the Finance Industry\n" +
                "Intermediate\n" +
                "Backend\n" +
                "\n" +
                "Yuri Geronimus\n" +
                "Yuri Geronimus\n" +
                "\n" +
                "Tech leader, Verifone\n" +
                "\n" +
                "What happens when a null pointer crash isn't just a bug — it's a compliance incident? Payment systems are one of the few places where the gap between \"it compiles\" and \"it's correct\" has real financial and legal consequences. This is a story about using Kotlin's type system as an architectural tool to close that gap.\n" +
                "\n" +
                "Here's what we'll cover:\n" +
                "\n" +
                "Why Java wasn't enough — the specific failure modes that triggered the migration: null crashes in transaction processing, broken rollback flows, and sensitive data leaking into logs at the worst possible moment\n" +
                "Type-driven design in practice — how sealed hierarchies, value classes, and null-safety were used to make invalid payment states literally unrepresentable, and PCI-scoped data traceable through the type system — not through discipline\n" +
                "Coroutines where it counts — structuring async money movement so that failure paths are explicit, not accidental The ripple effect on the team — how stronger types changed code reviews, simplified testing, and turned audit prep from a scramble into a checklist\n" +
                "Migrating without a rewrite — practical strategies for introducing Kotlin into a live system built on Java and C++\n" +
                "Measuring what changed — concrete metrics: incident class reductions, compliance workflow improvements, and what actually moved the needle\n" +
                "You will learn a set of patterns you can apply immediately, even if payments are nowhere near your domain, because the core problem is universal: making correctness enforceable by the compiler, not by hope."),
        MemoryRecord("May 22 2026, 10:15 – 11:00\n" +
                "\n" +
                "\n" +
                "Advanced Kotlin Native Integration\n" +
                "Advanced\n" +
                "Multiplatform\n" +
                "\n" +
                "Tadeas Kriz\n" +
                "Tadeas Kriz\n" +
                "\n" +
                "Senior Kotlin Developer at Touchlab\n" +
                "\n" +
                "When compiling Kotlin Multiplatform code for native platforms, the compiler produces object files and then links them together. Other libraries and programs can then use the resulting library as a dependency.\n" +
                "\n" +
                "While this process is similar to other native dependencies, there's a major limitation. There should be only one Kotlin Multiplatform native binary in your project.\n" +
                "\n" +
                "In this talk we'll take a look at the impact of including multiple Kotlin Multiplatform binaries in an application, look at ways to split the compilation into multiple smaller pieces, and discuss potential solutions for larger projects requiring complex repository structures."),
        MemoryRecord("May 22 2026, 11:15 – 12:00\n" +
                "\n" +
                "\n" +
                "How I Learned to Stop Worrying and Love Value Semantics (in Kotlin)\n" +
                "Intermediate\n" +
                "Language and best practices\n" +
                "\n" +
                "Marat Akhin\n" +
                "Marat Akhin\n" +
                "\n" +
                "Researcher @ Kotlin Language Evolution, JetBrains\n" +
                "\n" +
                "Kotlin developers often juggle references and mutable objects, both in server-side and mobile applications. In many cases, adopting value semantics makes code easier to read, reason about, and test. This session explains what value semantics actually is, why it matters, and how to apply it effectively in Kotlin without being afraid of a \"complicated mental model\" or \"too many allocations.\"\n" +
                "\n" +
                "The talk starts by clearly defining value semantics in contrast to reference semantics: identity vs equality, mutation vs copying, and how those ideas map to familiar Kotlin features such as data classes and their copy() function, up-and-coming value classes, and (im)mutable collections. It outlines the benefits of value-centric design: simpler reasoning about state, safer concurrency, fewer \"who mutated this?\" bugs, -- and then focuses on the real trade-offs: \"more\" apparent copying, potential allocation overhead, and changes in API and data model design.\n" +
                "\n" +
                "Code examples and simple benchmarks demonstrate how value-semantics-oriented designs can still perform well on the JVM, and how to lean on features like value classes to make them practical. Attendees leave with a concrete mental model of value semantics in Kotlin, a realistic view of its pros and cons, and practical guidelines for where adopting it pays off and where it might not."),
        MemoryRecord("May 22 2026, 11:15 – 12:00\n" +
                "\n" +
                "\n" +
                "Idiomatic Kotlin applications with Spring Boot 4\n" +
                "Intermediate\n" +
                "Backend\n" +
                "\n" +
                "Sébastien Deleuze\n" +
                "Sébastien Deleuze\n" +
                "\n" +
                "Spring Framework core committer\n" +
                "\n" +
                "In this brand new talk, Sébastien shares his guidance on how to write idiomatic Kotlin applications in 2026 with Spring Boot by focusing on various aspects: build, null-safe APIs, logging, configuration, serialization, observability, API versioning, resilience, efficiency, tests, persistence, AI, etc.\n" +
                "\n" +
                "He will leverage the latest Kotlin extensions and Spring Boot 4 features in multiple short examples and demos to share tips and recipes that should be easily actionable for Kotlin server-side developers."),
        MemoryRecord("May 22 2026, 11:15 – 12:00\n" +
                "\n" +
                "\n" +
                "Redefining Machine Learning with Kotlin: A Device-First Approach to AI\n" +
                "Introductory and overview\n" +
                "Multiplatform\n" +
                "AI\n" +
                "\n" +
                "Michal Harakal\n" +
                "Michal Harakal\n" +
                "\n" +
                "Data scientist, Deutsche Telekom AG\n" +
                "\n" +
                "Large Language Models have revolutionized AI — but their centralized nature comes with real costs: concentration of knowledge, privacy risks, and latency. What if Kotlin developers could flip the script, bringing powerful AI directly onto devices with an open-source, developer-friendly machine learning framework? In this talk, we’ll take you inside our journey of building SKaiNET, a brand-new framework written from scratch in Kotlin Multiplatform. We’ll start by exploring the limitations of today’s tools, then walk step-by-step through defining neural networks in Kotlin using a type-safe DSL, compiling them into compute graphs, and running lightweight models like convolutional nets and compact LLMs completely offline — all in pure Kotlin. You’ll learn how Kotlin’s strengths — coroutines, type safety, and multiplatform support — enable low-latency, privacy-first AI that runs directly on-device. With features like flexible tensor layouts and support for multiple file formats, SKaiNET bridges the gap between mobile development and data science. It’s open-source. It’s powerful. And you’re invited to help shape its future. Expect code, insights, and a hands-on look at how Kotlin (and SKaiNET) is quietly redefining mobile AI."),
        MemoryRecord("May 22 2026, 11:15 – 12:00\n" +
                "\n" +
                "\n" +
                "Build Tools API: a stable interface for the Kotlin compiler\n" +
                "Intermediate\n" +
                "Extensibility/Tooling\n" +
                "Other\n" +
                "\n" +
                "Wojtek Kalicinski\n" +
                "Wojtek Kalicinski\n" +
                "\n" +
                "Software Engineer @ Kotlin Build Tools\n" +
                "\n" +
                "The Kotlin compiler is the heart of the Kotlin ecosystem, but integrating it reliably into custom build systems, IDEs, or other tools has long presented challenges. Historically, interactions often relied on command-line interfaces (CLI) or internal, unstable APIs, making support for features like incremental compilation and multiplatform projects (KMP) difficult to maintain.\n" +
                "\n" +
                "Enter the Kotlin Build Tools API (BTA): a new, stable, and programmatic interface designed to simplify these integrations. BTA offers a consistent way to perform common compiler operations, starting with compiling Kotlin source files for the JVM platform - complete with full support for daemon/in-process modes and crucial features like incremental compilation, with other platforms and KMP to follow.\n" +
                "\n" +
                "In this talk, aimed at engineers building tools that rely on Kotlin compilation, we will delve into the historical pain points of compiler interaction, introduce BTA, and explain the architectural guarantees it provides. Attendees will receive a detailed technical overview of how to work with the API - from initialization to executing operations - and see real-world examples demonstrating how tools like the Kotlin Gradle Plugin (KGP) and Maven are already leveraging BTA for robust JVM compilation.\n" +
                "\n" +
                "Join us to learn how BTA provides a stable foundation, allowing you to build the next generation of powerful Kotlin tools."),
        MemoryRecord("May 22 2026, 13:00 – 13:45\n" +
                "\n" +
                "\n" +
                "Eval-Driven Development: The Fine Line Between Agentic Success and Failure\n" +
                "Intermediate\n" +
                "AI\n" +
                "\n" +
                "Urs Peter\n" +
                "Urs Peter\n" +
                "\n" +
                "Senior Software Engineer and JetBrains certified Kotlin Trainer\n" +
                "\n" +
                "Agentic systems unlock capabilities that traditional “deterministic” applications simply can’t deliver. But there’s a catch: their probabilistic nature introduces real and often unexpected risks—hallucinations, context drift, prompt degradation, and multi-step workflows that evolve in surprising ways. And you definitely don’t want to discover those in production.\n" +
                "\n" +
                "The good news: there is a remedy. We can borrow the most reliable practice from deterministic software—test-driven development—and adapt it to the agentic world. The result is Eval-Driven Development (EDD): a systematic, engineering-first approach to bringing reliability into inherently probabilistic systems.\n" +
                "\n" +
                "In this talk, we explore Eval-Driven Agentic Development and how it can transform your agents from unpredictable to reliable. We’ll dive into the techniques, tools, and patterns needed to make evaluation a first-class citizen of your development process—demonstrating all of these in a real-world application built with the powerful AI framework: Koog.\n" +
                "\n" +
                "Along the way, you will learn how to:\n" +
                "\n" +
                "Test agents at multiple layers—schema validation, tool correctness, decision flows, and end-to-end goal completion\n" +
                "Gather metrics that serve as the backbone of meaningful evaluations\n" +
                "Turn complex agent traces into actionable insight rather than noise\n" +
                "Use LLMs to generate test cases, assertions, synthetic data, and act as “judges” in your eval pipeline\n" +
                "Detect regressions when prompts, models, or data change\n" +
                "Build a continuous evaluation loop with real-world data—so your agents improve over time instead of quietly degrading\n" +
                "Evaluation-Driven Development is the only path forward for reliable, smart next-generation applications. Let's learn how to walk it - together!"),
        MemoryRecord("May 22 2026, 13:00 – 13:45\n" +
                "\n" +
                "\n" +
                "Practical Filament - Reshape your UI!\n" +
                "Introductory and overview\n" +
                "Multiplatform\n" +
                "Other\n" +
                "\n" +
                "Nicole Terc\n" +
                "Nicole Terc\n" +
                "\n" +
                "SWE @ HubSpot\n" +
                "\n" +
                "Let’s take a closer look at Filament, the real-time physically based rendering engine, and learn how to use it to build fun effects in our day -to-day UI.\n" +
                "\n" +
                "Using Compose Multiplatform, we will explore the main Filament features, and how to use them to create some particle and material based UI effects and interactions. We will cover how to set up Filament, how to work with its material system, and how to use shaders and lighting to create simple effects that react to touch and animations. All of this rooted in practical examples, without diving too much into low level graphics code.\n" +
                "\n" +
                "After this talk, you will have a better understanding of how Filament works, and how you can use it to create expressive and dynamic UI in your own projects.\n" +
                "\n" +
                "Keep it fun, keep it animated! :)"),
        MemoryRecord("May 22 2026, 13:00 – 13:45\n" +
                "\n" +
                "\n" +
                "Deconstructing OkHttp\n" +
                "Advanced\n" +
                "Backend\n" +
                "Android\n" +
                "\n" +
                "Jesse Wilson\n" +
                "Jesse Wilson\n" +
                "\n" +
                "Programmer\n" +
                "\n" +
                "OkHttp is a popular library for making network calls. You might use it directly, or with Ktor, Retrofit, Coil, or gRPC.\n" +
                "\n" +
                "But this is not a talk on how to use OkHttp. Instead, we’ll open up the code and look at its weird and clever implementation details. We’ll see connection lifecycles, cache state machines, and URL decoders. We’ll learn:\n" +
                "\n" +
                "How OkHttp’s own architecture is a stack of interceptors.\n" +
                "How you can generate certificates for testing HTTPS.\n" +
                "The extreme effort OkHttp makes for great performance.\n" +
                "Three different ways to extend OkHttp.\n" +
                "If you’d like to see some capable and efficient code in Kotlin, this talk is for you."),
        MemoryRecord("May 22 2026, 13:00 – 13:45\n" +
                "\n" +
                "\n" +
                "Sony’s KMP Journey: Scaling BLE & Hardware with Kotlin Multiplatform\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "Other\n" +
                "\n" +
                "Sergio Carrilho\n" +
                "Sergio Carrilho\n" +
                "\n" +
                "TechLead | Sony\n" +
                "\n" +
                "“You have 9 months to build iOS and Android apps from scratch for our next premium headphones. How you do it is up to you, but it has to work flawlessly.”\n" +
                "\n" +
                "This was the directive given to a small group of Android engineers at Sony in 2021. The requirements were brutal: high-speed BLE connectivity for real-time sensor data, robust background execution, and a UI capable of keeping pace with hardware innovation. The goal? To ensure the software experience matched the world-class quality of our hardware.\n" +
                "\n" +
                "Against conventional wisdom, we made a calculated bet on Kotlin Multiplatform (KMP), even though it was still in preview.\n" +
                "\n" +
                "In this session, I will take you inside Sony’s 6-year journey from a risky experiment to a global success story: the Sony | Sound Connect app, now installed on millions of devices.\n" +
                "\n" +
                "We’ll move far beyond simple code sharing and dive into the deep, hardware-driven challenges that pushed KMP to its limits. You will learn:\n" +
                "\n" +
                "The Hardware Challenge: How we balanced platform-specific BLE and background execution with shared KMP logic, and how we survived early threading and memory-model pain.\n" +
                "\n" +
                "The UI Evolution: Why we migrated from React Native to Compose Multiplatform while it was still in Beta, and how we integrated it with legacy native code to deliver a seamless Sony user experience.\n" +
                "\n" +
                "Navigating Stakeholder Fear: How we justified using “unstable” technology through risk analysis, fast iteration, and a lot of engineering scar tissue.\n" +
                "\n" +
                "This is not a theoretical talk. It’s a behind-the-scenes story of trial, error, and eventual success, proving that Kotlin Multiplatform is ready for the most demanding, hardware-first environments.\n" +
                "\n" +
                "As KMP and Compose Multiplatform reach full maturity in 2026, this talk offers the hindsight, patterns, and architectural lessons early adopters wish they had, and later adopters still need."),
        MemoryRecord("May 22 2026, 14:00 – 14:45\n" +
                "\n" +
                "\n" +
                "Context parameters and API design\n" +
                "Intermediate\n" +
                "Language and best practices\n" +
                "\n" +
                "Alejandro Serrano Mena\n" +
                "Alejandro Serrano Mena\n" +
                "\n" +
                "Researcher @ Kotlin Language Evolution Team, JetBrains\n" +
                "\n" +
                "Context parameters, a relatively new feature in the Kotlin language, provides new choices for API design. This choice, however, also brings new questions, especially in their relation to receivers.\n" +
                "\n" +
                "This talk describes some of the most important details from the context parameter design that library authors should take into account. We then describe the \"spotlight principle\" as a general guide on the context parameter / extension conundrum, and see how the general guidance applies in a few common scenarios."),
        MemoryRecord("May 22 2026, 14:00 – 14:45\n" +
                "\n" +
                "\n" +
                "Full-Stack Kotlin AI: Powering Compose Multiplatform apps with Koog & MCP\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "Android\n" +
                "AI\n" +
                "\n" +
                "John O'Reilly\n" +
                "John O'Reilly\n" +
                "\n" +
                "Software Engineer @ Neat\n" +
                "\n" +
                "This session will demonstrate how you can use the Koog AI agent framework to form the intelligent core of your Compose Multiplatform application.\n" +
                "\n" +
                "We'll also outline how to\n" +
                "\n" +
                "use \"local tools\" that give your agent additional capabilities on Android, iOS, and Desktop\n" +
                "connect to an MCP server developed using the Kotlin MCP SDK\n" +
                "use both cloud based and local on-device LLMs"),
        MemoryRecord("May 22 2026, 14:00 – 14:45\n" +
                "\n" +
                "\n" +
                "What Nobody Told Us About Shipping Kotlin to iOS\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "Android\n" +
                "\n" +
                "Suhyeon (Leah) Kim\n" +
                "Suhyeon (Leah) Kim\n" +
                "\n" +
                "Woowa bros. (Delivery Hero) Android Developer & Educator\n" +
                "\n" +
                "Three Android developers. No iOS experience. A two-month deadline to ship an internal app to both platforms. We went with Compose Multiplatform, and the UI layer worked well with 100% Compose. What nobody warned us about was everything underneath — the boundary between Swift and Kotlin.\n" +
                "\n" +
                "After running the app in production for about a year, we've collected a set of problems and patterns worth sharing. This session covers three case studies from our production experience:\n" +
                "\n" +
                "Native State Observation: Using StateFlow as a bridge between iOS-native events and shared Compose UI — handling force updates, feature flags, and remote config with one pattern.\n" +
                "Integrating Non-KMP SDKs: A delegate pattern for Firebase (which has no KMP SDK), and the binary isolation behavior we didn't see coming.\n" +
                "SPM Umbrella Export: The fix for binary isolation that keeps your Gradle modules separate while compiling into a single iOS binary.\n" +
                "This session includes a Swift-Kotlin interop pitfalls cheat sheet and the story of what happened when we brought this architecture to the JetBrains booth at KotlinConf 2025."),
        MemoryRecord("May 22 2026, 14:00 – 14:45\n" +
                "\n" +
                "\n" +
                "Your Life on a Map: Private Geospatial Analytics with Kotlin DataFrame and Kandy\n" +
                "Intermediate\n" +
                "Backend\n" +
                "Other\n" +
                "\n" +
                "Aleksei Zinovev\n" +
                "Aleksei Zinovev\n" +
                "\n" +
                "Team Lead in Kotlin for Data Science @ JetBrains\n" +
                "\n" +
                "In the age of fitness trackers, smartwatches, cycling computers, and travel apps, each of us generates a huge amount of personal geographical data - daily steps, running routes, bike rides, hikes, city walks, and road trips. But how do we turn this raw stream of GPX, GeoJSON, KML, or TCX files into meaningful insights, clean datasets, and reliable analytics?\n" +
                "\n" +
                "These datasets are rich and deeply personal - and not everyone wants to upload them to cloud platforms or rely on whatever limited dashboards a mobile app provides. Sometimes the analytics you want simply aren’t there, and sometimes privacy matters more than convenience.\n" +
                "\n" +
                "In this talk, I’ll show how Kotlin DataFrame and Kandy can help you process and analyze personal GPS data entirely on your own machine. We’ll parse and clean tracks collected by everyday mobile apps, handle common anomalies and sensor glitches, enrich the data with useful metrics, and create just enough visualization to understand mobility patterns - without promising a full-blown GIS system.\n" +
                "\n" +
                "This session demonstrates a practical Kotlin-native workflow for anyone who wants deeper insights into their own movement data while keeping full control and privacy."),
        MemoryRecord("May 22 2026, 15:15 – 16:00\n" +
                "\n" +
                "\n" +
                "How Kotlin Powers Functional Design: MCP Edition\n" +
                "Intermediate\n" +
                "Backend\n" +
                "AI\n" +
                "\n" +
                "David Denton\n" +
                "David Denton\n" +
                "\n" +
                "Engineering Lead // Founder // Trainer // Speaker // Kotlin GDE // Co-creator of http4k\n" +
                "\n" +
                "We've seen this before. When we built http4k, we were using Kotlin to fight reflection-based magic, untestable architectures, and runtime failures that should have been caught as compile errors. The approach we took - treating everything as composable functions - solved these problems and created a toolkit developers love using.\n" +
                "\n" +
                "Now we think MCP SDKs are making the exact same mistakes. Complex frameworks tied to specific transports. Testing that requires running actual servers. Runtime errors from type mismatches that could be caught at compile time. And when the MCP spec shifted from SSE to HTTP streaming, tightly-coupled architectures struggled to adapt. It's 2015 all over again.\n" +
                "\n" +
                "Building an MCP SDK gave us a chance to test a hypothesis: were http4k's functional patterns actually universal, or just clever one-time tricks? This talk shows what happens when we applied the same principles to a completely different protocol:\n" +
                "\n" +
                "Layering abstractions - Separating protocol logic from transport mechanics\n" +
                "Functional capabilities - Binding behaviour to specifications without magic\n" +
                "In-memory testing - Pure functions that don't need infrastructure to verify\n" +
                "Compile-time safety - Type systems that catch errors before runtime\n" +
                "Composable modules - Reusing existing patterns (OAuth, Lenses, JSON-RPC) instead of building new ones\n" +
                "You'll see how Kotlin's features - extension functions, type aliases, operator overloading - enable these patterns to work across domains. More importantly, you'll see why functional simplicity consistently beats complexity, whether you're building HTTP servers or AI integrations.\n" +
                "\n" +
                "This is an object lesson in modular design: build simple, composable parts once, then watch them work everywhere."),
        MemoryRecord("May 22 2026, 15:15 – 16:00\n" +
                "\n" +
                "\n" +
                "TestBalloon: Kotlin testing is easier (and more fun) than you think\n" +
                "Intermediate\n" +
                "Extensibility/Tooling\n" +
                "\n" +
                "Oliver Okrongli\n" +
                "Oliver Okrongli\n" +
                "\n" +
                "TestBalloon author, Multiplatform Software at infix\n" +
                "\n" +
                "Bernd Prünster\n" +
                "Bernd Prünster\n" +
                "\n" +
                "Senior IT Security Expert @ A-SIT Plus\n" +
                "\n" +
                "You want an easier way to write tests? Parameterize tests in plain Kotlin? Reuse a series of tests? Easily extend own your test setup? Have first-class support on all platforms? All without struggling with a huge framework API?\n" +
                "\n" +
                "TestBalloon is a new test framework that brings the power of Kotlin to your test setup. With a small-surface API, a hierarchical test structure and an extensible DSL, TestBalloon makes Kotlin testing easy.\n" +
                "\n" +
                "How does TestBalloon fit into the existing test landscape? Why can you keep your favorite assertions library or just use Power Assert? How does a next-generation framework cooperate with legacy JUnit 4, but also the latest JUnit 6? How well can it support all platforms up to Wasm/WASI? Why do nested, concurrent or parallel tests work on platforms that don’t natively support it? Get ready for some surprises as we’ll look into how deeply TestBalloon integrates with the existing infrastructure.\n" +
                "\n" +
                "Discover modern testing patterns and strategies. You’ll see lots of practical examples, ranging from simple unit tests with less boilerplate to advanced testing with coroutines and generated data. We’ll cover parameterized tests, data-driven testing, and fixtures, which handle shared or isolated state across multiple tests. And we’ll explore how simple custom test functions handle common scenarios, like flaky tests, in a way that’s tailored to your specific use cases. Finally, we’ll dive into larger test setups, how to efficiently structure them, and how to successfully migrate them to TestBalloon with surprisingly little effort.\n" +
                "\n" +
                "Across the complete range of testing on all Kotlin targets from mobile across server-side to full multiplatform testing, you’ll learn a set of effective techniques and patterns. And you’ll discover how TestBalloon makes your testing life easier by opening the gates for the superpower that you already have: Your Kotlin skills.\n" +
                "\n" +
                "At the end of this talk, you’ll be able to firmly the answer the question: \"How can I master Kotlin testing with ease, and make my team release with joy and confidence, every time?\""),
        MemoryRecord("May 22 2026, 15:15 – 16:00\n" +
                "\n" +
                "\n" +
                "Teaching Kotlin for the AI Era: Tips, Tools, and Practical Insights\n" +
                "Introductory and overview\n" +
                "Language and best practices\n" +
                "AI\n" +
                "Other\n" +
                "Education\n" +
                "\n" +
                "Anastasiia Birillo\n" +
                "Anastasiia Birillo\n" +
                "\n" +
                "Head of Education Research Group @ JetBrains Research\n" +
                "\n" +
                "Daniil Karol\n" +
                "Daniil Karol\n" +
                "\n" +
                "Researcher @ Education Research, JetBrains Research\n" +
                "\n" +
                "AI is not only transforming software development but also redefining how we teach programming. As this landscape evolves, programming courses must adapt to meet new industry demands. Traditional methods, like teaching basic syntax or relying heavily on lectures, are no longer enough. Instead, we need to rethink both what we teach and how we teach, equipping students with skills relevant to an AI-driven world.\n" +
                "\n" +
                "In this talk, we will share industry insights on how AI is already shaping the software development world, connect these trends to programming education, and explore how universities are integrating this into their programming courses. We’ll highlight how all of this maps to Kotlin, helping you design a Kotlin course that aligns with the rapidly evolving industry.\n" +
                "\n" +
                "Key topics include:\n" +
                "\n" +
                "Teaching Kotlin fundamentals alongside the development of AI agents\n" +
                "The new technical and problem-solving skills developers need to succeed in the AI era\n" +
                "The limitations of traditional teaching methods and how interactive, AI-driven tools can enhance engagement\n" +
                "The roles AI can play in programming education (e.g., automated feedback, AI code reviewers) and where human expertise remains critical\n" +
                "Attendees will leave with actionable insights and ready-to-use exercises for their own courses. Whether you’re an educator, curriculum designer, or industry instructor, this talk will empower you to prepare students for the challenges and opportunities of programming in the AI era."),
        MemoryRecord("May 22 2026, 15:15 – 16:00\n" +
                "\n" +
                "\n" +
                "Adventures in Whimsical UX: The Tug-of-War Between Delight & Performance\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "Android\n" +
                "Extensibility/Tooling\n" +
                "Language and best practices\n" +
                "Other\n" +
                "\n" +
                "Lauren Darcey\n" +
                "Lauren Darcey\n" +
                "\n" +
                "Founder | Engineering Leader | Author & Speaker\n" +
                "\n" +
                "Eric Kuck\n" +
                "Eric Kuck\n" +
                "\n" +
                "Founder | Principal Software Engineer\n" +
                "\n" +
                "Lauren from product wants a future-facing mobile app full of highly responsive and rich visuals, robust animations, immersive soundscapes, and meaningful haptics. Eric from engineering wants to ensure the app starts up quickly, doesn’t drop frames, and runs on a cheap, 5-year-old tablet without OOMing on launch. Their product strategy requires both.\n" +
                "\n" +
                "In this fun, dialogue-style session, mobile performance experts and newly minted co-founders Lauren Darcey and Eric Kuck explore the eternal tension between \"making it delightful\" and \"making it performant.\"\n" +
                "\n" +
                "What happens when mobile performance-focused developers lean in to building some of the most intensive user experiences, from particle effects to shared element transitions, and push the limits of what to expect from mobile devices with KMP and CMP?\n" +
                "\n" +
                "In 2026, the bar for app quality has never been higher. We move beyond simple \"moments of delight\" to architect apps where whimsy is the core feature, not just a decoration. We dig into the heavy lifting required to support this vision: the specific animation frameworks, asset pipelines, and multimedia choices needed to drive next-gen UX without killing the battery or grinding the device frame rates to a halt.\n" +
                "\n" +
                "This is a candid look at the architectural and performance tradeoffs facing developers today with KMP and CMP. We demonstrate how Compose Multiplatform allows us to bridge the gap between high-impact design and hardcore engineering constraints in ways we never could before.\n" +
                "\n" +
                "You’ll leave with new ideas on how to incorporate foundational performance posture into your apps, and more confidence in using the powerful cross-platform frameworks and device features to their fullest potential."),
        MemoryRecord("May 22 2026, 16:15 – 17:00\n" +
                "\n" +
                "\n" +
                "Spec-Driven Development with AI Agents: From High-Level Requirements to Working Software\n" +
                "Intermediate\n" +
                "AI\n" +
                "\n" +
                "Anton Arhipov\n" +
                "Anton Arhipov\n" +
                "\n" +
                "Developer Advocate @ JetBrains\n" +
                "\n" +
                "AI coding agents are powerful, but they often feel unpredictable. Without structure, they can jump into implementation, miss requirements, or generate code you can’t easily track. Spec-driven development is a practical approach that brings order to this process.\n" +
                "\n" +
                "The method is simple: start with clear, high-level requirements, refine them into a detailed development plan, then break that plan into a task list with trackable steps. The AI agent works from these artifacts—requirements.md, plan.md, and tasks.md—instead of ad-hoc prompts. Each step becomes explicit, reviewable, and repeatable.\n" +
                "\n" +
                "In this talk, I’ll show how to apply spec-driven development and explain my intuition for this approach. We’ll walk through an example: documenting requirements, generating a plan, creating tasks, and guiding the AI through execution one step at a time. Along the way, you’ll see techniques for controlling workflow, reviewing changes, and avoiding “black box” code generation.\n" +
                "\n" +
                "If you’ve tried coding with AI tools but found them chaotic, this session will give you a framework to make them reliable partners."),
        MemoryRecord("May 22 2026, 16:15 – 17:00\n" +
                "\n" +
                "\n" +
                "Moments When Things Go Wrong\n" +
                "Intermediate\n" +
                "Extensibility/Tooling\n" +
                "Other\n" +
                "\n" +
                "Aurimas Liutikas\n" +
                "Aurimas Liutikas\n" +
                "\n" +
                "Software Engineer at Google / Gradle Fellow\n" +
                "\n" +
                "Sometimes you find yourself with a bug in a library or a tool you are using causing things to fail or even worse fail flakily. This talk will be a guide on how to take it from there. We'll walk through examples of non-determinism, race-conditions, undocumented behavior and others to see what we can learn to make the process to a working build/application faster. We'll look into an example of a race condition in the Kotlin Gradle Plugin. We'll hone our skills in investigation, isolation of the issue to create a standalone reproduction, and finally getting it resolved. We'll discuss at what point you should care about a problem or simply leave it alone. The stories will be inspired by Aurimas' work on AndroidX libraries."),
        MemoryRecord("May 22 2026, 16:15 – 17:00\n" +
                "\n" +
                "\n" +
                "Turbocharged Kotlin/Native on AWS Lambda\n" +
                "Advanced\n" +
                "Backend\n" +
                "\n" +
                "Ian Botsford\n" +
                "Ian Botsford\n" +
                "\n" +
                "Sr. Software Development Engineer at Amazon\n" +
                "\n" +
                "AWS Lambda is a powerful tool for serverless architectures but many examples and tools assume you're working in Python, Node.js, or Java. This talk demonstrates fast, maintainable Lambda functions in your preferred language!\n" +
                "\n" +
                "In this session, we'll go from zero to fully-deployed Kotlin/Native Lambda functions, with real performance data and practical tradeoffs at every step. You'll learn how to build a custom Lambda runtime, structure your code for serverless, and to package & deploy your application. Throughout the talk we'll highlight how to measure & optimize for cold starts, concurrency, and efficiency. Whether you're hitting Lambda timeout limits, paying for wasted cold start time, or just curious about pushing Kotlin to new environments, this talk gives you the tools to evaluate and implement Kotlin/Native on Lambda."),
        MemoryRecord("May 22 2026, 16:15 – 17:00\n" +
                "\n" +
                "\n" +
                "Developing Music Creation Apps for Web, Desktop and Android\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "\n" +
                "Phil Burk\n" +
                "Phil Burk\n" +
                "\n" +
                "Independent music and audio software researcher\n" +
                "\n" +
                "Writing music creation apps for multiple platforms is challenging. We need cross platform, low latency audio. We also need a UI that can follow the musical events. And for multiplayer apps we need cross platform network communication.\n" +
                "\n" +
                "Learn how we solved the audio problem using expected/actual classes and multiple host specific implementations, including WebAudio. We will examine the issues around using co-routines for real-time audio and how it relates to state flow. We will also discuss the conversion of an old general purpose modular synthesis library from Java to Kotlin Multiplatform and how we modernized the API.\n" +
                "\n" +
                "The UI required some novel techniques including custom drawing and adaptive layout. We will also show how to support drag gestures using either a mouse or a finger.\n" +
                "\n" +
                "For networking we used ktor and also developed a server based relay to transfer web-socket traffic to our existing TCP/IP based collaboration server.\n" +
                "\n" +
                "We will demonstrate the use of these techniques in two music creation apps. One is a multiplayer online drum machine. The other is a practice app that shows fingering for guitar and keyboard as your custom composition is played.\n" +
                "\n" +
                "If you are building real-time audio applications then this session will provide the architectural insights and production-ready techniques that can help you succeed.")
    )


    public final val DAY_ONE = listOf<MemoryRecord>(
        MemoryRecord("May 21 2026, 10:15 – 11:00\n" +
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
                "Come for the Spring and stay for the Bootiful Kotlin."),
        MemoryRecord("May 21 2026, 10:15 – 11:00\n" +
                "\n" +
                "\n" +
                "Keeping Tabs on Your Data: AndroidX Storage for the Web\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "\n" +
                "Daniel Santiago Rivera\n" +
                "Daniel Santiago Rivera\n" +
                "\n" +
                "Software Engineer @ Google\n" +
                "\n" +
                "Elif Bilgin Morris\n" +
                "Elif Bilgin Morris\n" +
                "\n" +
                "Software Engineer @ Google\n" +
                "\n" +
                "Join the AndroidX Team as they talk about the two Kotlin Multiplatform storage libraries - Room and DataStore - and their support for the Web platform!\n" +
                "\n" +
                "In this talk, the team will introduce the API changes that made it possible to support Web for these libraries, as well as demonstrate how you can take an existing project that uses Room or DataStore and have it work on the Web.\n" +
                "\n" +
                "They will also go over some of the challenges and complexities that were encountered to support WASM/JS and the technologies used such as Origin Private File System (OPFS) and Web Workers."),
        MemoryRecord("May 21 2026, 10:15 – 11:00\n" +
                "\n" +
                "\n" +
                "A tale of the Gradle DSLs\n" +
                "Intermediate\n" +
                "Extensibility/Tooling\n" +
                "\n" +
                "Paul Merlin\n" +
                "Paul Merlin\n" +
                "\n" +
                "Gradle Build Tool Principal Software Engineer\n" +
                "\n" +
                "Part of Gradle’s mission is to provide an elegant and extensible declarative build language that enables expressing any build in a clear and understandable way.\n" +
                "\n" +
                "Gradle started with a dynamic Groovy DSL, then introduced a static Kotlin DSL, and is now moving towards a purely declarative configuration language inspired by Kotlin. We’ll discuss the evolution of Gradle DSLs and highlight the lessons learned and the tangible benefits enabled by each step of the journey.\n" +
                "\n" +
                "In this talk, we will discuss the trade-offs between flexibility and other factors such as maintainability, user experience, and IDE support. We’ll explore the distinction between software definition and build logic and how separating them satisfies the distinct needs of software developers, build engineers, and plugin developers.\n" +
                "\n" +
                "Finally, we will also discuss how to make the most of the Kotlin DSL in the present, while preparing for the future."),
        MemoryRecord("May 21 2026, 10:15 – 11:00\n" +
                "\n" +
                "\n" +
                "All platforms are unique but some platforms are more unique than others\n" +
                "Advanced\n" +
                "Multiplatform\n" +
                "Other\n" +
                "\n" +
                "Konstantin Tskhovrebov\n" +
                "Konstantin Tskhovrebov\n" +
                "\n" +
                "Compose Multiplatform @ JetBrains\n" +
                "\n" +
                "Compose Multiplatform supports all modern platforms for writing applications. To achieve this, we at JetBrains devote a lot of time and attention to deep integration with each platform. Every platform has its own unique challenges. In this talk, I want to focus on how I supported several features on the web target. What problems and peculiarities I encountered, and how I solved them. How the same problems were solved in other frameworks. And why there is not just one web target, but not even three, but six, if not more!"),
        MemoryRecord("May 21 2026, 11:15 – 12:00\n" +
                "\n" +
                "\n" +
                "Evolving Language Defaults\n" +
                "Intermediate\n" +
                "Language and best practices\n" +
                "\n" +
                "Michail Zarečenskij\n" +
                "Michail Zarečenskij\n" +
                "\n" +
                "Lead Language Designer @ Kotlin\n" +
                "\n" +
                "When designing a programming language, we decide what’s safe, what’s convenient, and what’s practical. These choices become our defaults, the way we believe most programs should be written in that language.\n" +
                "\n" +
                "However, defaults evolve over time. What once seemed like a good idea may later become a source of bugs and friction. In fact, wrong defaults are often one of the main reasons new programming languages emerge.\n" +
                "\n" +
                "In this session, we’ll explore how programming languages deal with their defaults. What tools do they have at their disposal, and what are the costs of changing defaults? We’ll look at how languages transition from mutability to immutability, adopt null-safety, and add deeper analyses to track object locality and many more. Expect examples from C#, Java, Swift, Dart, and, of course, how we’re evolving defaults in Kotlin!"),
        MemoryRecord("May 21 2026, 11:15 – 12:00\n" +
                "\n" +
                "\n" +
                "Kotlin/Wasm: Finally, the missing piece for a full stack Kotlin webapp!\n" +
                "Intermediate\n" +
                "Backend\n" +
                "Other\n" +
                "\n" +
                "Dan Kim\n" +
                "Dan Kim\n" +
                "\n" +
                "Engineering Manager, Lover of Dogs, Donut & Pizza Enthusiast\n" +
                "\n" +
                "Building a full stack webapp entirely using Jetbrains frameworks and Kotlin has long been a dream of mine. If you’re like me (a longtime Android and backend developer), you want to write everything in Kotlin including the front end, but doing that has historically been the hardest, trickiest part. While there are some frameworks that can help bridge the gap, it’s always felt a little disjointed when integrating them with the rest of the stack.\n" +
                "\n" +
                "But no longer! With Kotlin/Wasm reaching Beta and having full support in modern browsers, we finally have the missing piece to do everything in our webapp using Kotlin and Jetbrains’ well-supported frameworks in a performant, pixel-perfect way. We’ll walk through building a full stack webapp from top to bottom using Kotlin/Wasm + Compose Multiplatform + Coroutines + Exposed + Ktor, finally uniting the UI, business logic, database, and server. Through code examples and contextual discussion you’ll get a solid introduction on how to use Kotlin and its frameworks at every level of the stack, why that’s so desirable, why Kotlin/Wasm is a key unlock, as well as an introduction to frameworks you might not have used yet but should consider (Exposed, Ktor). Let’s go spin up some fully Kotlinized webapps!"),
        MemoryRecord("May 21 2026, 11:15 – 12:00\n" +
                "\n" +
                "\n" +
                "Metro Under the Hood\n" +
                "Advanced\n" +
                "Multiplatform\n" +
                "Extensibility/Tooling\n" +
                "Other\n" +
                "\n" +
                "Zac Sweers\n" +
                "Zac Sweers\n" +
                "\n" +
                "Kotlin/Mobile Person\n" +
                "\n" +
                "Metro is, first and foremost, a multiplatform dependency injection framework. It’s also an advanced and complex Kotlin compiler plugin. In this talk, we’ll go under the hood and learn how much of Metro’s magic works in the compiler and what kind of code it’s generating. This is an advanced talk and assumes familiarity with DI frameworks like Metro, Dagger, etc. You don’t need to be familiar with compiler plugins, but we will be getting into the nitty gritty so come ready to learn!"),
        MemoryRecord("May 21 2026, 11:15 – 12:00\n" +
                "\n" +
                "\n" +
                "Opinionated Ktor Services\n" +
                "Introductory and overview\n" +
                "Backend\n" +
                "Language and best practices\n" +
                "\n" +
                "Simon Vergauwen\n" +
                "Simon Vergauwen\n" +
                "\n" +
                "Developer Advocate at JetBrains & OSS (arrow-kt) Maintainer\n" +
                "\n" +
                "Ktor is an unoppionionated framework with a plugin system, and coroutines based implementation. It can easily integrate with any existing framework or SDK. This allows you to freely architect your applications as desired, but might leave you with some questions about best practices, or trade-offs. In this talk I'll give an oppionated overview of building Ktor services. Discussing trade-offs between DI approaches, code organisation, integrating 3rd party SDKs, testing best practices, and automatically generating API documentation."),
        MemoryRecord("May 21 2026, 13:00 – 13:45\n" +
                "\n" +
                "\n" +
                "What's New in Compose Multiplatform: Better Shared UI for iOS and Beyond\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "\n" +
                "Sebastian Aigner\n" +
                "Sebastian Aigner\n" +
                "\n" +
                "Developer Advocate at JetBrains\n" +
                "\n" +
                "Márton Braun\n" +
                "Márton Braun\n" +
                "\n" +
                "Developer Advocate @ JetBrains\n" +
                "\n" +
                "Compose Multiplatform lets you build beautiful UI with idiomatic Kotlin for Android, iOS, Desktop, and Web apps! It’s stable, production-ready, constantly evolving, and it already powers the experiences of millions of users every day. Its declarative nature also makes it a perfect fit for building cross-platform apps in the age of agentic development.\n" +
                "\n" +
                "As a framework that can be adopted incrementally rather than requiring a full rewrite, you can start using it risk-free even in existing apps. Your Android skills seamlessly transfer to other platforms, with tools like Navigation 3 already available for Compose Multiplatform.\n" +
                "\n" +
                "In this talk, we’ll take a hands-on look at everything that’s new and exciting. iOS improvements like faster rendering, enhanced input handling, and better interop that enables the use of Liquid Glass elements. Web features including accessibility, interop, and other improvements.\n" +
                "\n" +
                "And of course, we’ll discuss the developer experience: with a unified @Preview system, a mature Hot Reload solution, and a thriving ecosystem that covers all important areas of modern app development."),
        MemoryRecord("May 21 2026, 13:00 – 13:45\n" +
                "\n" +
                "\n" +
                "How google.com/search builds on Kotlin coroutines for highly scalable, streaming, concurrent servers\n" +
                "Intermediate\n" +
                "Backend\n" +
                "\n" +
                "Sam Berlin\n" +
                "Sam Berlin\n" +
                "\n" +
                "Senior Staff Software Engineer, Search Infra @ Google\n" +
                "\n" +
                "Alessio Della Motta\n" +
                "Alessio Della Motta\n" +
                "\n" +
                "Senior Staff Software Engineer, Search Infra @ Google\n" +
                "\n" +
                "Learn how google.com/search routes every search through server-side Kotlin to enable low-latency highly asynchronous/streaming codepaths. With the advent of AI, streaming is more important than ever. This talk will explore how Google Search adopted Kotlin on the server to enable streaming fast, safe and massively scalable results. Learn about a data-graph interface description language we call “Qflow” that connects asynchronous data definitions, where developers implement business logic in Kotlin. Follow as we explore how we’ve instrumented coroutines to collect latency signals and surface usable critical paths with slack/drag support, removed sharp edges of coroutines, surfaced streams as Flows, and avoided common pitfalls. See mistakes we’ve made along the way and how we’ve fueled a revolution in server development by simplifying “asynchronous by default”."),
        MemoryRecord("May 21 2026, 13:00 – 13:45\n" +
                "\n" +
                "\n" +
                "Real-World Data Science With Kotlin Notebook\n" +
                "Intermediate\n" +
                "Extensibility/Tooling\n" +
                "AI\n" +
                "Other\n" +
                "\n" +
                "Adele Carpenter\n" +
                "Adele Carpenter\n" +
                "\n" +
                "Software Engineer at Trifork Amsterdam\n" +
                "\n" +
                "Life can be messy, and so can your data set.\n" +
                "\n" +
                "As developers, we are spoilt for choice when it comes to tooling that makes data science a breeze. These days, we don't even need to install Python!\n" +
                "\n" +
                "The Kotlin ecosystem gives you everything you need to have you inspecting a data set within minutes.\n" +
                "\n" +
                "But how do you know that your conclusions are the right ones? You can have your computer spit out a nice pretty answer, but is it pretty and correct? How can you be sure?\n" +
                "\n" +
                "In this talk, I will use Kotlin tools to analyse a real-world dataset from the sport of powerlifting, taking you through the methods and pitfalls of data analysis.\n" +
                "\n" +
                "We will cover\n" +
                "\n" +
                "Understanding your data set\n" +
                "Principles of data analysis and verifying your results\n" +
                "Accessing and manipulating the dataset with Postgres and DataFrame\n" +
                "Selecting an appropriate plot and presenting your findings with the Kandy Library\n" +
                "With a solid mix of theory and practical application, you will leave this talk with the knowledge to inspect a data set, form a research question, collect the data and plot the result, all without ever leaving the comfort of your IDE."),
        MemoryRecord("May 21 2026, 13:00 – 13:45\n" +
                "\n" +
                "\n" +
                "Kotlin Performance Tracing on Android: From Coroutines to Reality\n" +
                "Advanced\n" +
                "Android\n" +
                "\n" +
                "Akniyet Arysbayev\n" +
                "Akniyet Arysbayev\n" +
                "\n" +
                "Delivery Hero (Berlin), Senior software engineer at App Performance team\n" +
                "\n" +
                "Kotlin’s coroutines and Flow APIs make asynchronous programming elegant — but when things get slow, they can also make performance opaque. What’s actually happening behind all those suspend functions and dispatchers?\n" +
                "\n" +
                "In this talk, we’ll explore what Kotlin’s concurrency features really look like under the microscope of Perfetto — Android’s modern performance tracing tool. You’ll see how coroutine scopes, dispatchers, and suspending functions appear on the system trace, and how to interpret their behavior in real-world applications.\n" +
                "\n" +
                "We’ll dive into how Kotlin constructs translate to threads, tasks, and context switches at runtime, revealing common bottlenecks like dispatcher overloads or nested coroutine hierarchies. Along the way, we’ll discuss techniques to instrument your own traces, correlate them with Kotlin runtime states, and visualize structured concurrency in action.\n" +
                "\n" +
                "By the end, you’ll not only understand what your Kotlin code is really doing on the CPU — you’ll have practical strategies for profiling, debugging, and optimizing coroutines in production Android apps."),
        MemoryRecord("May 21 2026, 14:00 – 14:45\n" +
                "\n" +
                "\n" +
                "Local Lifetimes for Kotlin\n" +
                "Advanced\n" +
                "Language and best practices\n" +
                "\n" +
                "Ross Tate\n" +
                "Ross Tate\n" +
                "\n" +
                "Programming-Languages Researcher and Consultant\n" +
                "\n" +
                "Many objects are meant to be used only \"locally\", in the sense that they should not escape from the current function into the \"global\" world. For example, buildList is given a function that is meant to be used solely by buildList, and buildList calls that function with a MutableList that is meant to be used only by that function. Kotlin's experimental CallsInPlace contract can enforce the former, but currently there is nothing for the latter.\n" +
                "\n" +
                "In this talk, I will present a preliminary design we have developed for adding enforceable \"locality\" to Kotlin as a lightweight form of limited-lifetime objects. With it, library designers can let users write blocks that are guaranteed to have only temporary access to privileged objects. Those objects can be mutable views for building collections, or they can be capabilities indicating that code is executing within the critical section of some lock. Similarly, developers can use locality to prevent accidentally leaking temporary internal objects.\n" +
                "\n" +
                "Beyond preventing bugs, locality enables more advanced forms of control. Because local objects cannot outlive the function call that created them, they can safely break to or return from that function, in addition to accessing the current state of its local variables. They can even suspend computation when called within a suspendable function. So locality provides a surprisingly lightweight form of (algebraic) effect polymorphism, with which one can build systems that can work in both synchronous and asynchronous settings.\n" +
                "\n" +
                "Besides new functionality, I will cover how this design integrates into the existing Kotlin ecosystem. The design has an \"opt-in\" nature that lets libraries adopt it as the need arises. At the same time, it is highly backwards compatible, so such adoption can be guaranteed to not break existing users (except where intended to disallow misusages of the library). And while some of the design enables platform-specific optimizations, like stack-allocating objects in Kotlin/Native, overall it can integrate well with existing interopability across platforms. Finally, type-outference enables this new functionality to be checked reliably and efficiently."),
        MemoryRecord("May 21 2026, 14:00 – 14:45\n" +
                "\n" +
                "\n" +
                "Concurrency Patterns for Modern High Performance Kotlin Servers\n" +
                "Intermediate\n" +
                "Backend\n" +
                "Language and best practices\n" +
                "\n" +
                "Bowen Feng\n" +
                "Bowen Feng\n" +
                "\n" +
                "Software Engineer @Google\n" +
                "\n" +
                "Kotlin coroutines give us powerful tools for asynchronous server programming, but using them well requires more than knowing launch, async, or Flow in isolation. High-performance servers are built from recurring concurrency patterns: small, composable ways to structure work, stream results, isolate slow dependencies, and control producer-consumer boundaries.\n" +
                "\n" +
                "In this session, we will explore several useful concurrency patterns by building a simplified AI assistant server live. We will break complex server behavior into distinct concurrency challenges and show how Kotlin’s async primitives provide elegant, structured answers: generator-style flows for more responsive event streams, fan-in for concurrent execution, sequence numbers for handling out-of-order responses, coarse and fine-grained timeouts for reliability, request hedging to improve tail latency, and backpressure and buffering for slow clients.\n" +
                "\n" +
                "The demo is intentionally small, but it mirrors real server-side problems: many independent async operations, variable dependency latency, partial responses, cancellation, and streaming output. By the end, you will have a practical mental model for composing coroutines, structured concurrency, channels, and Flow into clear, reusable concurrency building blocks for Kotlin servers."),
        MemoryRecord("May 21 2026, 14:00 – 14:45\n" +
                "\n" +
                "\n" +
                "RemoteCompose: Building for remote surfaces with Compose\n" +
                "Introductory and overview\n" +
                "Android\n" +
                "\n" +
                "Yuri Schimke\n" +
                "Yuri Schimke\n" +
                "\n" +
                "Staff Software Engineer, Google\n" +
                "\n" +
                "An introduction to RemoteCompose.\n" +
                "\n" +
                "Focusing on the Compose & Kotlin frontend for the RemoteCompose technology. A guided walk through State, Expressions, Actions and Components.\n" +
                "\n" +
                "Building up to examples of typical use cases and how to implement amazing UIs reaching to different remote surfaces. And the many possible meanings of Remote on Android platforms and otherwise."),
        MemoryRecord("May 21 2026, 14:00 – 14:45\n" +
                "\n" +
                "\n" +
                "Kotlin/JS: Past, Present and Future\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "\n" +
                "Artem Kobzar\n" +
                "Artem Kobzar\n" +
                "\n" +
                "Team Lead of Kotlin/JS @ JetBrains\n" +
                "\n" +
                "In this talk, as the team lead and product owner of the JS target, I will share the past vision of Kotlin/JS as a competitor to TypeScript, and the new one as a great addition to KMP projects with native UI.\n" +
                "\n" +
                "I will describe to you my team and the major projects we are currently working on, which the community has been inquiring about extensively: an unlimited JsExport (codename, project \"All Might\") and modern JS support (codename, project \"Luffy\") that should be available on some stages in the fall of 2026.\n" +
                "\n" +
                "I will also share my mid-term vision for the compilation target and our next big focuses.\n" +
                "\n" +
                "It will be a deep dive and extension for this blog post: https://blog.jetbrains.com/kotlin/2025/05/present-and-future-kotlin-for-web/"),
        MemoryRecord("May 21 2026, 15:15 – 16:00\n" +
                "\n" +
                "\n" +
                "Why Most AI Agents Never Scale? Building Enterprise-Ready AI with Koog\n" +
                "Intermediate\n" +
                "Backend\n" +
                "Multiplatform\n" +
                "AI\n" +
                "\n" +
                "Vadim Briliantov\n" +
                "Vadim Briliantov\n" +
                "\n" +
                "JetBrains, Koog, Technical Lead\n" +
                "\n" +
                "AI agents are everywhere — but most of them break the moment you try to use them for anything real. Token costs explode, behavior becomes unpredictable, and primitive “LLM + loop” architectures simply don’t scale beyond flashy demos.\n" +
                "\n" +
                "At JetBrains, we’ve been building agents that power real products used by millions. Koog is the open-source Kotlin and JVM framework that came out of this experience and was released at the KotlinConf 2025 exactly 1 year ago. In this talk, we’ll introduce Koog 1.0.0-RC and show how its design makes AI agents scalable, predictable, and ready for production.\n" +
                "\n" +
                "Koog gives Kotlin and Java teams a complete toolset for building agents as well-structured, type-safe systems — whether you’re using simple functional agents, graph strategies, or planning-based approaches. It integrates deeply with the JVM and Kotlin Multiplatform ecosystems, including Spring, Spring AI, Ktor, Langfuse, W&B Weave, AWS Agent Core, Google Agent Engine, and full support for Android and Gemma-based local agents.\n" +
                "\n" +
                "We’ll also look at how Koog handles challenges that most agent frameworks avoid:\n" +
                "\n" +
                "Managing cost and context at scale through strategy-driven decomposition.\n" +
                "Modeling domain behavior using strongly-typed steps, so agents produce reliable, controlled outputs instead of guesswork.\n" +
                "Persisting and checkpointing agent state for fault recovery and long-running workflows.\n" +
                "Observing, evaluating, and improving agents with OpenTelemetry, Langfuse, and W&B Weave.\n" +
                "By the end, you’ll understand why most AI agents don’t scale and how Koog helps you build the ones that do: agents that run across JVM and KMP targets, integrate cleanly with existing systems, and remain robust under real-world load.\n" +
                "\n" +
                "If you want to bring AI agents into production without rewriting your stack or sacrificing reliability, this talk is for you."),
        MemoryRecord("May 21 2026, 15:15 – 16:00\n" +
                "\n" +
                "\n" +
                "Peeling back the Layers: A Navigation3 Deep Dive\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "Android\n" +
                "Other\n" +
                "\n" +
                "Marcello Galhardo\n" +
                "Marcello Galhardo\n" +
                "\n" +
                "Android @ Google\n" +
                "\n" +
                "Ian Lake\n" +
                "Ian Lake\n" +
                "\n" +
                "Android Architecture @ Google\n" +
                "\n" +
                "Join us as we explore the Navigation3 API surface and peel back the layers of the library via the various NavDisplay overloads. We will provide insight into the decision behind each overload, how you would use each of them, and the helper APIs that assist you in building your custom logic. This will show you how to fully take advantage of the different building blocks that Navigation3 provides."),
        MemoryRecord("May 21 2026, 15:15 – 16:00\n" +
                "\n" +
                "\n" +
                "Expedited Shipping: Accelerating iOS Development with KMP at Amazon\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "\n" +
                "Jessalyn Wang\n" +
                "Jessalyn Wang\n" +
                "\n" +
                "Software Engineer at Amazon\n" +
                "\n" +
                "This talk covers developing with Kotlin Multiplatform and iOS at scale using App Platform, an open-source lightweight application framework for state and memory management. Amazon Delivery ships a variety of applications spanning multiple device types and platforms that help facilitate the delivery process of millions of packages every day. These applications often talk to each other and share similar features in different form factors. We want to ship fast while maintaining feature parity across applications, and Kotlin Multiplatform is playing a big role in helping us accomplish this!\n" +
                "\n" +
                "We've been using App Platform for a few years now in Android and JVM/Linux, but recently took the initiative to flesh out iOS support. iOS integration came with its own challenges, and we learned a lot. We’ll briefly introduce App Platform and where we have adopted it, then take a deeper look at our journey to iOS integration. It will cover how we introduced support for SwiftUI, defined patterns for navigation, onboarded real-world use cases that now serve hundreds of thousands of delivery drivers, and how we are tackling development at scale in an organization with hundreds of developers and dozens of teams."),
        MemoryRecord("May 21 2026, 15:15 – 16:00\n" +
                "\n" +
                "\n" +
                "The State of Amper\n" +
                "Intermediate\n" +
                "Backend\n" +
                "Multiplatform\n" +
                "Extensibility/Tooling\n" +
                "\n" +
                "Joffrey Bion\n" +
                "Joffrey Bion\n" +
                "\n" +
                "Software Developer @ JetBrains Amper\n" +
                "\n" +
                "Amper is the new kid on the block in the build tools landscape. In this talk, we'll see exciting new features that we cooked during the past year, like plugins, publication, and some cool IDE features. We'll also have a peek at what's coming next."),
        MemoryRecord("May 21 2026, 16:15 – 17:00\n" +
                "\n" +
                "\n" +
                "Talking to terminals (and how they talk back)\n" +
                "Intermediate\n" +
                "Multiplatform\n" +
                "\n" +
                "Jake Wharton\n" +
                "Jake Wharton\n" +
                "\n" +
                "Android Developer @ Skylight\n" +
                "\n" +
                "Have you ever wondered how Gradle renders multiple progress bars below the scrolling output? Or how a Linux installer renders full screen in the terminal? What about how curl somehow displays a progress bar despite having its output redirected to a file?\n" +
                "\n" +
                "This talk will explore how command-line applications communicate with the terminal. From basic elements such as colors and the terminal size to advanced behavior like frame synchronization, images, and keyboard events.\n" +
                "\n" +
                "Our journey will be in Kotlin, of course, and cover talking to OS-specific APIs, the challenges of JVM vs. Kotlin/Native, and finally some reusable libraries to make your life easier.\n" +
                "\n" +
                "Modern terminals are powerful systems which can do a lot more than just display text. Let's use them to their full potential!"),
        MemoryRecord("May 21 2026, 16:15 – 17:00\n" +
                "\n" +
                "\n" +
                "Increasing quality of AI generated Kotlin code\n" +
                "Introductory and overview\n" +
                "AI\n" +
                "\n" +
                "Sergei Rybalkin\n" +
                "Sergei Rybalkin\n" +
                "\n" +
                "AI & Kotlin Expert\n" +
                "\n" +
                "Discover practical strategies and recent advancements for improving the quality of Kotlin code produced by AI models. We will follow the ups and downs of advancing Kotlin code generation in large scale codebases.\n" +
                "\n" +
                "This talk explores common challenges in AI-generated code, shares best practices for evaluation and refinement, and highlights tools and techniques that help developers ensure reliability, readability, and maintainability in Kotlin projects powered by AI."),
        MemoryRecord("May 21 2026, 16:15 – 17:00\n" +
                "\n" +
                "\n" +
                "Why Is My IntelliJ So Slow? ...And What Does Your Code Have to Do With It\n" +
                "Intermediate\n" +
                "Extensibility/Tooling\n" +
                "\n" +
                "Anna Kozlova\n" +
                "Anna Kozlova\n" +
                "\n" +
                "Software Developer @ JetBrains\n" +
                "\n" +
                "If you've ever wondered why your IDE crawls when working on seemingly innocent code, you're not alone. In this talk, we won't dive into JVM flags, garbage collector tuning, or obscure performance hacks. Instead, we'll explore how your Kotlin code can have a surprising impact on IDE performance. We'll show how small changes in your code style can lead to noticeable improvements. By understanding how your IDE parses, indexes, and analyzes code, you'll learn how to write code that plays nicely with your tools. It will save a lot of time – not only for you now, but also for your teammates and your future self."),
        MemoryRecord("May 21 2026, 16:15 – 17:00\n" +
                "\n" +
                "\n" +
                "Crafting delightful experiences\n" +
                "Introductory and overview\n" +
                "Multiplatform\n" +
                "Android\n" +
                "Other\n" +
                "\n" +
                "Ian Leshan\n" +
                "Ian Leshan\n" +
                "\n" +
                "Creating delightful UI in Compose\n" +
                "\n" +
                "Jetpack Compose gives us powerful APIs to craft interfaces, but standard implementations often miss opportunities to create truly delightful user experiences. This talk deep-dives into a single interaction. Slide to dismiss! I will demonstrate how thoughtful animation layering transforms a basic gesture into something that feels polished and intuitive.\n" +
                "\n" +
                "We'll build a complete slide-to-dismiss component, exploring:\n" +
                "\n" +
                "using spring physics for natural, responsive feedback\n" +
                "with fluid but interruptible motion\n" +
                "that guide users, like adding animated effects that communicate certain state changes\n" +
                "that gives the user tactile feedback on their interaction\n" +
                "Each layer builds on the last, showing the progression from a basic swipe to a rich interaction that communicates state, provides confirmation cues, and feels satisfying to use. You'll see how small details, like clever uses of drop shadows, create interfaces that users intuitively understand without explanation.\n" +
                "\n" +
                "The presentation itself will be built entirely in , with live interactive demonstrations that demonstrate these topics in realtime. And later on, attendees can study this code to learn and put into practice the topics explored in this talk.\n" +
                "\n" +
                "You'll leave with a complete understanding of how to combine Compose's animation APIs into interactions that elevate your app from functional to fantastic."),
        MemoryRecord("May 21 2026, 17:15 – 18:00\n" +
                "\n" +
                "\n" +
                "The Lord of Collection Functions - The Fellowship of Kotlin\n" +
                "Introductory and overview\n" +
                "Language and best practices\n" +
                "Other\n" +
                "\n" +
                "Ben Kadel\n" +
                "Ben Kadel\n" +
                "\n" +
                "Android / Mobile Platform Engineer\n" +
                "\n" +
                "A darkness has awoken in Center-earth, an ancient evil is reaching out of the shadows of every corrupt codebase, intent on bringing destruction & algorithmic oppression to all that call this world home. Everything that once was cherished will be lost, if the growing scourge is not defeated & cast back into the fires from whence it came…\n" +
                "\n" +
                "That my dear friends, is where you come in…\n" +
                "\n" +
                "Join the Kotlin fellowship on an exciting journey to save Center-earth from the imperative evil that was thought long extinct, but is now looping back once more! Help restore pure functional programming to this peaceful realm, ensure immutability & defeat the evil Dark Lord For-ron.\n" +
                "\n" +
                "Together, we will explore the expansive array of Kotlin Collection Functions; these allow us to perform useful tasks on collections, like Set, Map, & List. Enabling us to transform, check, analyse, & aggregate the contents of the collection. We will unlock their secrets—understanding where to wield them, and how to apply their power for maximum effect, including (but not limited to):\n" +
                "\n" +
                "filter, map & partition.\n" +
                "\n" +
                "flatMap, zip & groupBy.\n" +
                "\n" +
                "associateWith, windowed & runningFold.\n" +
                "\n" +
                "If we survive, you will take with you a deep comprehension of all of these functions (and many more), expanding your technical repertoire, to help you overcome any complex coding challenge (even the treacherous Advent of Code trials).\n" +
                "\n" +
                "So, are you ready to fight the sinister Lord For-ron & trade imperative code for the elegant power of functional programming? Prepare for a perilous adventure—join the fellowship…\n" +
                "\n" +
                "The fate of Center-earth is in your hands…"),
        MemoryRecord("May 21 2026, 17:15 – 18:00\n" +
                "\n" +
                "\n" +
                "Robocoders: The [K]agematch\n" +
                "Introductory and overview\n" +
                "Backend\n" +
                "Multiplatform\n" +
                "Language and best practices\n" +
                "AI\n" +
                "\n" +
                "Viktor Gamov\n" +
                "Viktor Gamov\n" +
                "\n" +
                "Principal Developer Advocate, Confluent\n" +
                "\n" +
                "Baruch Sadogursky\n" +
                "Baruch Sadogursky\n" +
                "\n" +
                "Member of DevRel Staff, Tessl AI\n" +
                "\n" +
                "AI coding assistants love to brag about their Python and JavaScript skills. Cool story. But can they handle Kotlin? In this live experiment, two developers will use leading AI tools (including JetBrains Junie and Claude Code) to build identical Kotlin applications from scratch: a Ktor backend, a Kotlin.js frontend, tests, and deployment. 35 minutes. No rehearsal. We're testing whether these AIs can actually: Navigate Kotlin's type system (nullable types, sealed classes, reified generics) Write idiomatic coroutines and Flow transformations Use Kotlin-specific libraries (kotlinx.serialization, Ktor, Exposed) Debug compiler errors that aren't just \"semicolon missing\" Generate code that doesn't make Kotlin developers cry The rumor is that LLMs are trained mostly on Python/JS codebases. If that's true, we're about to find out—in the most entertaining way possible. Expect spectacular failures. Bring skepticism of epic proportions and bad jokes. Let's find out if AI can Kotlin. You decide: After watching both attempts succeed (or struggle), vote on whether these tools are ready for production Kotlin work, or if we're still better off with good old IntelliJ muscle memory."),
        MemoryRecord("May 21 2026, 17:15 – 18:00\n" +
                "\n" +
                "\n" +
                "Go Get It, with Kotlin: Lessons Learned Evolving Uber’s Java Backend\n" +
                "Intermediate\n" +
                "Backend\n" +
                "Language and best practices\n" +
                "\n" +
                "Ryan Ulep\n" +
                "Ryan Ulep\n" +
                "\n" +
                "TL, JVM Platform @ Uber\n" +
                "\n" +
                "At Uber, our JVM backend operates at an extensive scale and has historically been developed with Java. Like many companies, we explored what it would mean to introduce Kotlin into that ecosystem not just as a language choice, but as a way to evolve how we build and maintain services.\n" +
                "\n" +
                "I’ll walk through the implementation and experiments we ran, the assumptions we challenged, and what we learned technically, organizationally, and culturally about introducing a new language into a large, fast-moving monorepo. We’ll cover what worked, what didn’t, and what signals actually matter when making language decisions: from tooling and correctness, to developer experience, to the hidden costs of fragmentation.\n" +
                "\n" +
                "If you’re thinking about evolving your backend ecosystem, this is a story about how to approach it, how to know when to push forward, and when to pivot."),
        MemoryRecord("May 21 2026, 17:15 – 18:00\n" +
                "\n" +
                "\n" +
                "Engineering High-Performance Multiplatform Graphic Rendering with Jetpack Compose\n" +
                "Advanced\n" +
                "Multiplatform\n" +
                "Android\n" +
                "\n" +
                "Tunji Dahunsi\n" +
                "Tunji Dahunsi\n" +
                "\n" +
                "Software Engineer\n" +
                "\n" +
                "Rahul Behera\n" +
                "Rahul Behera\n" +
                "\n" +
                "Android Engineer @ Airbnb, ex-Instagram\n" +
                "\n" +
                "Standard animation libraries often force a compromise. GIFs consume bandwidth, Lottie struggles with complex rasters, and video formats lack frame-perfect alpha transparency. Furthermore, replicating complex text effects using these vector or raster formats is inefficient and bloated and can result in glyph shaping issues in different languages.\n" +
                "\n" +
                "To drive user engagement and measurable business impact, we need tools that are easy to deploy and cost effective to maintain. In this talk, we'll cover two explorations: a custom high-fidelity animated image sequence engine for complex visuals, and TextWave—a specialized engine for animating glyphs that offers superior efficiency and control over binary size compared to standard alternatives.\n" +
                "\n" +
                "Coordinating these components to run at high FPS across 3 platforms is a massive engineering challenge. Does each platform implement it natively, or is there room for a multiplatform implementation?\n" +
                "\n" +
                "In this session, we will share the architecture of building these advanced rendering engines in both native and multiplatform scenarios. We will move beyond basic UI to discuss:\n" +
                "\n" +
                "Rendering the custom graphics on each platform natively.\n" +
                "Rendering the custom graphics on each platform with Compose multiplatform with Skia including working with the Kotlin Native memory model and hardware bitmaps including before-and-after profiler analysis.\n" +
                "The Rendering Pipeline: How we architected a decoding pipeline that manages byte[] ownership to prevent copies and massive memory pressure—specifically addressing the \"heap growth\" challenges in Kotlin Native when loading compressed assets.\n" +
                "Coordinating text animations with raster sequences, and the measurable impact this performance boost had on bookings.\n" +
                "Interesting nuances of byte array management accross JS, Java, and Native environments.\n" +
                "Join us for a deep technical dive into the state of cross-platform graphics, featuring real-world benchmarks, profiler screenshots, and the lessons learned from rendering pixels at scale.")
    )
}