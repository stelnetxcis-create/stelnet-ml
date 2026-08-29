# StelNet ML — Mobile Actions API

Mobile Actions lets a local model trigger safe, scoped device functions through a structured tool-calling interface. Each action is exposed to the model as a tool with typed parameters; the runtime executes the corresponding Android operation and returns a result string.

## Registering a new action

1. Add an enum entry in `Android/src/app/src/main/java/dev/stelnet/ml/customtasks/mobileactions/Actions.kt`.
2. Create a tool definition in `MobileActionsTools.kt` with `@Tool` and `@ToolParam`.
3. Handle the action in `MobileActionsViewModel.performAction(...)`.
4. If the action needs device context, extend `getSystemPrompt()` in `MobileActionsTask.kt`.

## Tool contract

- Tool methods must return `Map<String, String>`.
- Side effects happen through the `onFunctionCalled: (Action) -> Unit` callback.
- Do not launch arbitrary `Intent`s outside the registered action set.

## Example

```kotlin
@Tool(description = "Set the device volume to a percentage.")
fun setVolume(
  @ToolParam(description = "Volume level from 0 to 100.") level: Int
): Map<String, String> {
  onFunctionCalled(SetVolumeAction(level))
  return mapOf("result" to "Volume set to $level")
}
```

## System prompt

The runtime injects the current date, time, and day of week into every session so the model can reason about time without external APIs.

## Security

All actions run in the app’s local process. No network access is granted to model-generated tool calls. The action whitelist is static and reviewed at build time.

## Build

```bash
cd /mnt/storage/.xenna/stelnet-ml/Android
./gradlew assembleRelease
```
