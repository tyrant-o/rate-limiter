# Rate Limiter System (Java)

This project implements a rate limiting system using a modular and extensible design. It simulates how real-world systems control the number of requests sent to a resource within a defined time window.

The system uses a strategy-based design to allow flexible rate limiting algorithms.

--- 

## Architecture Overview

The system follows a layered design:

```
Client (Main)
   ↓
Proxy (RemoteResourceProxy)
   ↓
RateLimiter (Core Logic)
   ↓
Strategy (WindowLimiterStrategy)
```

---

## Workflow
Step-by-step execution flow:

1. Client Request
    - Main sends multiple requests via RemoteResourceProxy
2. Proxy Interception
    - RemoteResourceProxy intercepts all requests
    - Acts as a gatekeeper before hitting the actual resource
3. Rate Limiter Check
    - Proxy delegates to RateLimiter
    - RateLimiter decides whether to allow or reject
4. Strategy Execution
    - RateLimiter uses a strategy (via LimiterStrategy)
    - Example: WindowLimiterStrategy
5. Decision
    - If allowed → request forwarded to RemoteResource
    - If blocked → rejection response returned
6. Response
    - RemoteResourceResponse encapsulates result

---

## Low-Level Design (UML)

![Rate Limiter UML](https://lh3.googleusercontent.com/d/1D1VkbBfBlIzrg79kIrni7VZHtGSlb4OS)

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