# Multi-Threaded Java Application

A simple Java multi-threading demonstration project that can be deployed quickly. This project showcases various multi-threading concepts including thread pools, synchronization, producer-consumer patterns, and thread-safe data structures.

## Features

- **Multi-Threaded Task Processor**: Demonstrates thread pool usage with concurrent task processing
- **Producer-Consumer Pattern**: Shows how multiple threads can safely share data using BlockingQueue
- **Thread-Safe Counters**: Compares different synchronization mechanisms (AtomicInteger, ReentrantLock, synchronized)
- **Quick Deployment**: Ready-to-run scripts for Windows
- **Configurable Parameters**: Customizable thread counts, task numbers, and queue sizes

## Quick Start

### Prerequisites
- Java 8 or higher
- Maven 3.6 or higher

### One-Click Setup and Run

1. **Quick Setup** (Builds and packages the application):
   ```bash
   quick-multithreaded-setup.bat
   ```

2. **Run Applications** (Interactive menu):
   ```bash
   run-multithreaded.bat
   ```

### Manual Commands

1. **Build the project**:
   ```bash
   mvn clean compile
   ```

2. **Run specific applications**:
   ```bash
   # Multi-Threaded Task Processor (default: 4 threads, 10 tasks)
   mvn exec:java -Dexec.mainClass="com.taskmanager.MultiThreadedTaskProcessor"
   
   # Producer-Consumer Demo (default: 3 producers, 2 consumers)
   mvn exec:java -Dexec.mainClass="com.taskmanager.ProducerConsumerDemo"
   
   # Thread-Safe Counter Demo
   mvn exec:java -Dexec.mainClass="com.taskmanager.ThreadSafeCounterDemo"
   ```

3. **Run with custom parameters**:
   ```bash
   # Task Processor with 8 threads and 20 tasks
   mvn exec:java -Dexec.mainClass="com.taskmanager.MultiThreadedTaskProcessor" -Dexec.args="8 20"
   
   # Producer-Consumer with custom settings
   mvn exec:java -Dexec.mainClass="com.taskmanager.ProducerConsumerDemo" -Dexec.args="15 4 3 8"
   ```

4. **Create executable JAR**:
   ```bash
   mvn clean package
   java -jar target/task-manager-app-1.0.0.jar
   ```

## Applications Overview

### 1. Multi-Threaded Task Processor
- **Purpose**: Demonstrates concurrent task processing using a thread pool
- **Features**: 
  - Configurable thread pool size
  - Simulated work with random processing times
  - Task failure simulation (10% failure rate)
  - Performance statistics
- **Usage**: `java -cp target/classes com.taskmanager.MultiThreadedTaskProcessor [threads] [tasks]`

### 2. Producer-Consumer Demo
- **Purpose**: Shows the producer-consumer pattern using BlockingQueue
- **Features**:
  - Multiple producer and consumer threads
  - Thread-safe queue with configurable capacity
  - Real-time progress monitoring
  - Statistics tracking
- **Usage**: `java -cp target/classes com.taskmanager.ProducerConsumerDemo [capacity] [producers] [consumers] [itemsPerProducer]`

### 3. Thread-Safe Counter Demo
- **Purpose**: Compares different synchronization approaches
- **Features**:
  - AtomicInteger (lock-free)
  - ReentrantLock (explicit locking)
  - Synchronized methods
  - Performance comparison
  - Correctness verification
- **Usage**: `java -cp target/classes com.taskmanager.ThreadSafeCounterDemo`

## Multi-Threading Concepts Demonstrated

### 1. Thread Pools
- `ExecutorService` with `Executors.newFixedThreadPool()`
- Task submission and execution
- Graceful shutdown with timeout

### 2. Thread-Safe Data Structures
- `AtomicInteger` for lock-free operations
- `BlockingQueue` for producer-consumer communication
- `ConcurrentHashMap` (implicit in collections)

### 3. Synchronization Mechanisms
- **AtomicInteger**: Lock-free, high-performance counter
- **ReentrantLock**: Explicit locking with try-finally blocks
- **Synchronized methods**: Implicit locking on object monitor

### 4. Producer-Consumer Pattern
- Thread-safe data sharing
- Blocking operations (put/take)
- Graceful thread termination

### 5. Exception Handling
- InterruptedException handling
- Thread interruption propagation
- Resource cleanup in finally blocks

## Performance Considerations

### Thread Pool Sizing
- **CPU-bound tasks**: Number of threads ≈ Number of CPU cores
- **I/O-bound tasks**: More threads (typically 2-4x CPU cores)
- **Mixed workloads**: Start with CPU cores + 1, tune based on performance

### Synchronization Overhead
1. **AtomicInteger**: Fastest, lock-free
2. **ReentrantLock**: Good performance, more control
3. **Synchronized**: Good performance, simpler code

### Memory Considerations
- Each thread consumes ~1MB of stack space
- Thread pools prevent thread creation overhead
- BlockingQueue provides backpressure control

## Example Output

### Multi-Threaded Task Processor
```
=== Multi-Threaded Task Processor Demo ===

Thread pool size: 4
Number of tasks: 10

pool-1-thread-1 starting: Task{id=1, name='Task-1', time=2341ms}
pool-1-thread-2 starting: Task{id=2, name='Task-2', time=1876ms}
pool-1-thread-3 starting: Task{id=3, name='Task-3', time=3124ms}
pool-1-thread-4 starting: Task{id=4, name='Task-4', time=1456ms}
...
pool-1-thread-2 completed: Task{id=2, name='Task-2', time=1876ms}

=== Processing Statistics ===
Completed tasks: 9
Failed tasks: 1
Total tasks: 10

Total processing time: 3124ms
```

### Producer-Consumer Demo
```
=== Producer-Consumer Demo ===
Queue capacity: 10
Producers: 3, Consumers: 2
Items per producer: 5

pool-1-thread-1 produced: Producer-1-Item-1
pool-1-thread-2 consumed: Producer-1-Item-1
pool-1-thread-3 produced: Producer-2-Item-1
...

=== Final Statistics ===
Items produced: 15
Items consumed: 15
Items remaining in queue: 0
```

## Troubleshooting

### Common Issues

1. **OutOfMemoryError**
   - Reduce thread pool size
   - Increase JVM heap size: `java -Xmx2g -jar target/task-manager-app-1.0.0.jar`

2. **Thread Starvation**
   - Increase thread pool size
   - Check for blocking operations in tasks

3. **Deadlocks**
   - Avoid nested locking
   - Use consistent lock ordering
   - Consider lock-free alternatives

### Performance Tuning

1. **Profile the application**:
   ```bash
   java -XX:+PrintGCDetails -XX:+PrintGCTimeStamps -jar target/task-manager-app-1.0.0.jar
   ```

2. **Monitor thread usage**:
   - Use JVisualVM or similar tools
   - Check for thread contention

3. **Tune JVM parameters**:
   ```bash
   java -Xms512m -Xmx2g -XX:+UseG1GC -jar target/task-manager-app-1.0.0.jar
   ```

## Architecture

```
src/main/java/com/taskmanager/
├── MultiThreadedTaskProcessor.java    # Main thread pool demo
├── ProducerConsumerDemo.java          # Producer-consumer pattern
├── ThreadSafeCounter.java             # Synchronization mechanisms
└── ThreadSafeCounterDemo.java         # Counter demo runner
```

## Dependencies

- **Java 8+**: Core language features
- **Maven**: Build and dependency management
- **No external dependencies**: Uses only Java standard library

## License

This project is part of the Task Manager application suite and follows the same licensing terms.

## Future Enhancements

- Web-based monitoring dashboard
- Distributed task processing
- Advanced thread pool configurations
- Performance benchmarking suite
- Integration with external task queues (Redis, RabbitMQ)
