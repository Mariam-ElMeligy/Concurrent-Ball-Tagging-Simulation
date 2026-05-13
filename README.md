# 🎯 Concurrent Ball Tagging Game Simulation

## 📖 Overview

This project implements and analyzes multiple concurrent versions of a ball tagging game using Java multithreading and synchronization concepts.

Two players compete to color randomly distributed balls on a court:

* 🔴 **Player A** tags balls in **RED**
* 🔵 **Player B** tags balls in **BLUE**

The project explores different concurrency models and compares their behavior, performance, and scalability.

---

# 📂 Project Structure

```text
Project/
│
├── SharedMemoryVersion/
│   └── Ball.java
│   └── Player.java
│   └── GameHost.java
│
├── MovementSimulationVersion/
│   └── Ball.java
│   └── MovingPlayer.java
│   └── MovementGame.java
│
├── MessagePassingVersion/
│   └── Ball.java
│   └── TagMessage.java
│   └── MessagePlayer.java
│   └── MessagePassingGame.java
│
├── Report.pdf
│
└── README.md
```

---

# 🚀 Implementations

## 1️⃣ Shared Memory Version

### 📌 Description

The base implementation uses a shared memory concurrency model where both player threads directly access and modify the same shared array of balls.

### 🧠 Key Concepts

* 🧵 Java Threads
* 🗂️ Shared Memory
* 🔒 Synchronization (`synchronized`)
* ⚠️ Race Conditions
* 🚧 Mutual Exclusion

### ✨ Features

* ⚡ Concurrent player execution
* 🛡️ Thread-safe ball tagging
* 🔐 Synchronization using object-level locks

---

## 2️⃣ Message Passing Version

### 📌 Description

This version replaces direct shared memory access with a message passing architecture.

Players communicate with the host using a thread-safe `BlockingQueue`.

### 🧠 Key Concepts

* 📬 Producer-Consumer Pattern
* 📨 Message Passing
* 📦 BlockingQueue
* 🔄 Inter-thread Communication

### ✨ Features

* ✅ Reduced shared-state conflicts
* 📥 Queue-based communication
* 🧮 Sequential message processing by the host

---

## 3️⃣ Movement Simulation Version

### 📌 Description

This version extends the game into a spatial movement simulation.

Players move across a 2D coordinate-based court using a random walk algorithm and may only tag nearby balls.

### 🧠 Key Concepts

* 🚶 Random Walk Movement
* 📏 Euclidean Distance
* 🗺️ Spatial Simulation
* ⚙️ Concurrent Movement Systems

### ✨ Features

* 🏟️ Coordinate-based court
* 🎯 Distance-limited tagging
* 🔄 Dynamic player movement
* 🎮 Realistic interaction constraints

---

# 📊 Concurrency Analysis

The project analyzes:

* ⚡ Parallel execution behavior
* 🔒 Synchronization overhead
* 📈 Speedup in concurrent systems
* 📦 Scalability with increasing numbers of balls
* 🆚 Shared memory vs message passing architectures

---

# 📐 Speedup Formula

Parallel speedup is defined as:

S = \frac{T_s}{T_p}

Where:

* ⏱️ `Ts` = sequential execution time
* ⚡ `Tp` = parallel execution time

The ideal speedup for two perfectly parallel players is:

S = 2

However, practical limitations such as:

* 🔒 synchronization overhead
* 🧵 thread scheduling
* 💻 CPU contention
* 🧠 memory access delays

reduce the actual speedup.

---

# 🛠️ Technologies Used

* ☕ Java
* 🧵 Java Threads
* ⚙️ Java Concurrency Utilities
* 🏗️ Object-Oriented Programming

---

# ▶️ How to Run

## 📌 Compile

```bash
javac FileName.java
```

## 📌 Run

```bash
java ClassName
```

### 💡 Example

```bash
javac MovementGame.java
java MovementGame
```

---

# 🎓 Learning Outcomes

This project demonstrates:

* 🧵 multithreading in Java
* 🔒 synchronization techniques
* ⚠️ race condition prevention
* 📨 message passing concurrency
* 📦 producer-consumer systems
* 🚶 movement simulation
* 📊 concurrent performance analysis

---
# Note:  
>Each implementation was intentionally separated into its own folder to maintain modularity, improve code organization, and clearly distinguish between the different concurrency models and simulation approaches explored in the project.  
>  
> Although some class names are reused (such as `Ball.java`), each version contains its own specialized implementation adapted to the corresponding concurrency or simulation model.  
>  
> A single consolidated `Report.pdf` was included to provide a unified comparative analysis of all implementations and bonuses.
---

# 👩‍💻 Author

**Mariam El-Meligy**
