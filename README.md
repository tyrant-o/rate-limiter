# Rate Limiter (Java)

A simple rate limiting system for controlling requests to external resources. Uses a pluggable design for different algorithms.

## How It Works

- Client sends requests through a proxy.
- Proxy checks rate limits before allowing access to the resource.
- Supports multiple strategies like fixed and sliding windows.
- Thread-safe and extensible.

## Components

- **Main**: Runs a test with multiple requests.
- **RemoteResourceProxy**: Checks limits and forwards requests.
- **RateLimiter**: Core logic with strategies.
- **Strategies**: FixedWindow and SlidingWindow for rate limiting.

## Usage

Configure limits and run Main.java to test.

---

## Project Structure

```
src/main/java/com/ratelimiter
    ├── Main.java                           // Application Entry Point
    ├── core/
    │    └── RateLimiter.java               // Decision Engine
    ├── factory/
    │    └──RateLimiterFactory.java         // Strategy Builder
    ├── model/
    │    └──RemoteResourceResponse.java     // Response wrapper
    ├── remote_resource/
    │    ├──RemoteResource.java             // Resource contract
    │    └──RemoteResourceProxy.java        // Access Controller
    └── strategy/
         ├──LimiterStrategy.java            // Strategy contract
         └──WindowLimiterStrategy.java      // Window logic

```

---

## 🛠️ Compilation & Execution

### **1. Compile**
```bash
javac -d out --source-path src/main/java src/main/java/com/ratelimiter/Main.java
```

### **2. Run**
```bash
java -cp out com.ratelimiter.Main
```

> **Note:**  
> The `-d out` flag keeps compiled `.class` files separate from source code.

---

## Key Features

1. Pluggable Strategies
    - Easily switch between rate limiting algorithms
    - Extensible without modifying core logic
2. Proxy-based Control
    - Clean separation between:
        - Resource access
        - Rate limiting logic
3. Concurrency Ready
    - Designed to be tested under multi-threaded load
    - Works with executor-based stress tests
4. Configurable Limits
    - Supports:
        - Request limit (e.g., 10 requests)
        - Time window (e.g., 1000 ms)
5. Clean Separation of Concerns
    - Each component has a single responsibility