# StelNet ML

StelNet ML is the mobile arm of the StelNet ecosystem. It brings on-device ML inference to Android through the **StelNet Inference Engine**, our custom runtime designed for low-latency, privacy-first model execution.

## StelNet architecture

StelNet Inference Engine is built on the StelNetSLM runtime format — a compact binary layout optimized for mobile NPUs and GPUs. The engine handles model loading, tensor scheduling, and memory management automatically. Snapdragon devices route compute through the Hexagon NPU when available; fallback paths cover Adreno GPU and CPU.

The app layer is written in Kotlin and follows the StelNet component architecture:
- **Model Layer** — discovery, download, and versioning of `.stelnetslm` packages
- **Runtime Layer** — inference sessions, token streaming, and multimodal preprocessing
- **UI Layer** — chat, benchmarking, and model management interfaces
- **Extension Layer** — skills, MCP tools, and mobile actions

## Why mobile lab

The Mobile Lab designation marks the beta phase of our on-device migration. We started with server-side inference and moved workloads to edge devices to reduce latency, cut infrastructure cost, and keep user data off the network. This app is the first public release of that migration.

## Features

- **Offline-first** — no cloud dependency after model download
- **Snapdragon NPU acceleration** — Hexagon/Adreno routing where supported
- **Multimodal input** — text, image, and audio
- **32K context** — long-form conversations and document analysis
- **Model manager** — browse, import, and switch models
- **Benchmark suite** — latency, throughput, memory profiling
- **Extensible** — skills, MCP tools, custom mobile actions

## Supported models

| Name | Parameters | Quant | Context | Snapdragon Ready |
|------|-----------|-------|---------|-----------------|
| Ciel 4B | 4B | 4-bit | 32K | Yes |
| Ciel 2B | 2B | 4-bit | 32K | Yes |
| Ciel 1.5B | 1.5B | 4-bit | 32K | Yes |

## Build

```bash
cd /mnt/storage/.xenna/stelnet-ml/Android
./gradlew assembleRelease
```

## Contributing

See `CONTRIBUTING.md`.

## License

Apache 2.0
