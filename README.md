# BWCommons

## Overview

Shared Java library used by multiple legacy BrainWaves services.

## Scope in BrainWaves

- Shared utility library (legacy)
- Intended to provide common abstractions:
  - Kafka producer/consumer interfaces
  - topic naming (`TopicID`)
  - common models/mappers/utilities

## Tech Stack

- Java 11
- Spring Boot library mode (`bootJar` disabled, regular `jar` enabled)
- Akka Kafka
- JPA/H2 helper config
- Gradle

## Build

```bash
./gradlew clean build
```

## Publish local artifact

```bash
./gradlew publishToMavenLocal
```

## Key Configuration / Integration

- Typical legacy consumers:
  - `ThinkGearReader`
  - `ThinkGearReaderFX`
  - `BWCoreEngine`
  - `BWMatcher`

## Status / Notes

- Treat as deprecated shared layer for new architecture work.
- Preferred path: split responsibilities into narrower libraries (`bw-contracts`, `bw-streaming-sdk`, `bw-dsp`).
