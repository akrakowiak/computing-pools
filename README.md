## Object Pool Pattern Implementation in Java

This project provides a robust, thread-safe implementation of the **Object Pool** and **Prototype** design patterns. It is designed to manage and reuse expensive-to-create `Computation` objects, optimizing performance in high-concurrency environments.

---

### ## Project Structure

* **Core Logic**: Located in the `src` folder, containing the pool implementation and computation logic.
* **Tests**: Located in the `test` folder, featuring functional and performance benchmarks.
* **Dependencies**: Configured via `Pool.iml`, supporting JUnit 4 and JUnit 5.8.1.

---

### ## Key Components

### 1. ObjectPool

The heart of the system. It manages a collection of objects using a `ConcurrentLinkedQueue`.

* **Acquisition**: Threads can call `acquire()` to get an object. If the pool is empty, the thread waits until an object is released.
* **Release**: Objects are returned via `release(T obj)`, which notifies waiting threads.
* **Dynamic Growth**: Uses reflection (`clonePrototype`) to instantiate new objects based on a provided prototype if the pool needs to expand.



### 2. Computation Interface

Defines the lifecycle of a task:

* `configure(String configuration)`: Sets the specific parameters for the task.
* `compute()`: Executes the logic.

### 3. Execution Model

* **`ComputationThread`**: A `Runnable` that encapsulates the acquire-configure-compute-release cycle. It ensures objects are returned even if interrupted.
* **`Job`**: A coordinator that spawns multiple threads to handle lists of configurations.

---

### ## Getting Started

#### Prerequisites

* **JDK**: Compatible with the project settings.
* **JUnit**: Versions 4 or 5.8.1 (for running tests).

#### Running the Application

The `Main` class serves as the entry point. It initializes three distinct pools for `ComputationA`, `ComputationB`, and `ComputationC`, each with an initial size of 5.

```java
ObjectPool<ComputationA> poolA = new ObjectPool<>(new ComputationA(), 5);
Job<ComputationA> jobA = new Job<>(poolA);
jobA.execute(List.of("Config1", "Config2"));

```

---

### ## Testing

#### Functional Tests

The `FunctionalTests` class validates:

* Single-thread acquisition and release.
* Multi-thread consistency to ensure objects are correctly returned to the pool after high-concurrency usage.

#### Performance Tests

The `PerformanceTests` class measures the time taken to process 100 tasks using only 10 pooled objects. It simulates a processing load with `Thread.sleep(10)` to verify the efficiency of the `wait()` and `notify()` mechanisms.

---

### ## Implementation Details

*  **Thread Safety**: All pool operations are synchronized using an internal `lock` object.


* **Generics**: The pool supports any class extending the `Computation` interface.


* **Reflection**: New instances are created using `prototype.getClass().getDeclaredConstructor().newInstance()`, allowing for flexible object creation without hardcoded constructors.
