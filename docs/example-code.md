# StelNet ML — Example Code

## Android integration

```kotlin
// Example: load a model and run a single-turn prompt
val model = Model(
  name = "Ciel 4B",
  modelFile = "ciel-4b.litertlm",
  taskTypes = listOf("llm_chat", "llm_prompt_lab"),
  llmSupportImage = true,
  llmSupportAudio = true,
)

val session = LlmSessionManager.createSession(model = model)
val response = session.generate(prompt = "Hello, StelNet.")
```

## Task wiring

```kotlin
@Module
@InstallIn(SingletonComponent::class)
internal object MyTaskModule {
  @Provides
  @IntoSet
  fun provideTask(@ApplicationContext context: Context): CustomTask {
    return MyCustomTask(context)
  }
}
```

See `Android/src/app/src/main/java/dev/stelnet/ml/ui/llmchat/LlmChatModelHelper.kt` for the runtime helper used by the app.
