# StelNet ML — API Reference

## Inference API

StelNet ML exposes on-device inference through the StelNet Inference Engine. Models are loaded from `.litertlm` bundles and executed on GPU or CPU depending on device capability.

## Model allowlist

The bundled allowlist lives at:
`app/src/main/assets/model_allowlists/1_0_19.json`

Each entry supports:
- `taskTypes`: task identifiers the model may be used for
- `llmSupportImage`: vision-capable input
- `llmSupportAudio`: audio-capable input
- `llmSupportMobileActions`: function-calling / device control
- `llmSupportTinyGarden`: structured gameplay tool use

## Tasks

| Task ID | Description |
|---|---|
| `llm_chat` | General on-device chat |
| `llm_agent_chat` | Agent skills with tool use |
| `llm_prompt_lab` | Single-turn prompt workflows |
| `llm_ask_image` | Image understanding |
| `llm_ask_audio` | Audio transcription / input |
| `llm_mobile_actions` | Device control via function calling |

## Adding a model

1. Place the `.litertlm` file under `models/` in the project.
2. Add an entry to the allowlist JSON.
3. Build and install the app.
4. Import the model from the Models screen.
