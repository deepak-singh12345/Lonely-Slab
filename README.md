# 📱 LonelySlab
### *Because your phone deserves to know where it is, even if you don't.*

---

> **"I built a sensor fusion system for contextual device placement classification."**
> — Me, describing this to my friends who immediately changed the subject.

---

## What Is This?

**LonelySlab** is an Android application that detects where your phone is at any given moment — in your hand, your pocket, a bag, or just lying on a table judging you.

It does this using accelerometer data, light sensor readings, orientation tracking, and touch events — fused together, windowed over time, extracted into features, and classified through a rule-based engine with temporal smoothing.

Yes, this is a real engineering project. No, there is no machine learning model. Yes, that was intentional. No, I'm not taking questions.

---

## Why Does This Exist?

Context-aware apps need to know how the user is holding their device. Is the screen off because it's in a pocket, or because it's on a table? Should a notification vibrate gently or go full emergency mode?

Your phone's OS kinda-sorta handles this. But I wanted to build it from scratch, understand every layer, and have something to show for it that isn't just another to-do list app.

Mission accomplished. Mostly.

---

## Architecture

```
Accelerometer ──┐
Light Sensor  ──┤──▶ SensorRepository ──▶ RollingWindowBuffer (5s)
Orientation   ──┤                                    │
Touch Tracker ──┘                                    ▼
                                           FeatureExtractor
                                                    │
                                                    ▼
                                     RuleBasedContextClassifier
                                                    │
                                                    ▼
                                           ContextSmoother
                                         (majority vote, n=5)
                                                    │
                                                    ▼
                                         HomeViewModel → UI
```

Clean layered architecture. Domain, data, and UI separated properly. No god classes. SOLID principles respected (mostly). The kind of code you write when you know someone might look at it.

---

## Detected Contexts

| Context | Description | How We Detect It |
|---|---|---|
| `IN_HAND` | You're actively using the phone | Touch events + orientation movement |
| `IN_POCKET` | Dark, calm, upright | Low light + low motion + no touch |
| `IN_BAG` | Dark, chaotic, unpredictable | Low light + high multi-axis accel variance |
| `ON_TABLE` | Flat, still, abandoned | Near-zero motion + stable orientation |
| `UNKNOWN` | We have no idea | All rules failed. Happens. |

---

## Tech Stack

- **Kotlin** — because Java is fine but we're not animals
- **Jetpack Compose** — declarative UI that makes XML layouts feel like archaeology
- **Android Sensor API** — `SensorManager`, `SensorEventListener`, `OrientationEventListener`
- **Kotlin Coroutines + StateFlow** — reactive, lifecycle-aware, no callback hell
- **MVVM** — `ViewModel`, `AndroidViewModel`, clean state management
- **Zero third-party ML dependencies** — rule-based classifier, hand-tuned thresholds, raw engineering

---

## Project Structure

```
lonelyslab/
├── data/
│   ├── buffer/          # RollingWindowBuffer — 5-second sliding window
│   ├── model/           # RawSensorEvent, SensorEventType
│   └── sensor/          # AccelerometerSource, LightSensorSource,
│                        # OrientationSource, TouchTracker, SensorRepository
├── domain/
│   ├── classifier/      # RuleBasedContextClassifier — the brain
│   ├── engine/          # ContextSmoother — the brain's therapist
│   └── model/           # FeatureVector, FeatureExtractor, PhoneContext,
│                        # SensorSnapshot, WindowSensorSample
└── ui/
    └── screen/home/     # HomeScreen, HomeViewModel, HomeUiState
```

---

## Key Engineering Decisions

**Rolling window buffer over fixed snapshots**
Sensor events arrive asynchronously at different rates. The buffer holds 5 seconds of timestamped samples regardless of event frequency, giving the feature extractor a consistent view of recent history.

**Orientation bucketing**
Raw orientation (0–359°) is bucketed into 4 cardinal quadrants before counting changes. This prevents noise near bucket boundaries from inflating the change count.

**Temporal smoothing**
The raw classifier output is noisy — a single mis-classified frame shouldn't flip the displayed context. `ContextSmoother` maintains a history of the last 5 predictions and returns the majority vote, giving stable, human-readable output.

**Touch tracking as a first-class signal**
Touch events don't come from the sensor API. `TouchTracker` records them separately and exposes a recent-touch count to the feature vector, making IN_HAND detection reliable even when the phone is stationary.

---

## What's Next (Roadmap)

- [ ] Add gyroscope source — rotational velocity is the missing signal for hand vs pocket
- [ ] Add `TYPE_GRAVITY` sensor — makes table detection bulletproof
- [ ] Fix-rate sampling tick (100ms) — prevent buffer flooding from high-frequency accel callbacks
- [ ] Foreground service — detect context with screen off
- [ ] Labeled data logging — build a test mode to actually measure accuracy
- [ ] TFLite classifier — swap rule engine for a trained model once enough labeled data exists

---

## Limitations (Honesty Section)

- Thresholds are tuned on one phone. Your Xiaomi might disagree.
- Pocket and bag detection depend heavily on your light sensor. Cargo shorts complicate things.
- No gyroscope yet. Coming soon. Don't @ me.
- Background detection doesn't exist. The app needs to be open. This is a prototype, not a product.
- `UNKNOWN` is a valid return value and will haunt you.

---

## Getting Started

Clone the repo, open in Android Studio, connect a physical device (emulators have fake sensors that will confuse everything), and run.

```bash
git clone https://github.com/deepak-singh12345/lonelyslab.git
```

No special setup. No API keys. No `.env` file. Just sensors, math, and vibes.

**Minimum SDK:** 24 (Android 7.0)
**Target SDK:** 35
**Language:** Kotlin
**Build System:** Gradle

---

## Built By

A developer who wanted to understand sensor fusion from first principles, got unreasonably invested in a rolling window buffer implementation at 1am, and ended up with something that actually works.

---

*LonelySlab — knowing where your phone is, so you don't have to think about it.*
