# Quick Start: Multi-Threaded Java Application

## 🚀 One-Click Deployment

### Option 1: Interactive Menu (Recommended)
```bash
run-multithreaded.bat
```
This will show you a menu to choose which application to run with different configurations.

### Option 2: Quick Setup
```bash
quick-multithreaded-setup.bat
```
This builds and packages the application, then shows you how to run it.

### Option 3: Direct Execution
```bash
# Multi-Threaded Task Processor (4 threads, 10 tasks)
java -cp target/classes com.taskmanager.MultiThreadedTaskProcessor

# Producer-Consumer Demo (3 producers, 2 consumers)
java -cp target/classes com.taskmanager.ProducerConsumerDemo

# Thread-Safe Counter Demo
java -cp target/classes com.taskmanager.ThreadSafeCounterDemo
```

## 📋 What You Get

### 1. Multi-Threaded Task Processor
- **Purpose**: Demonstrates concurrent task processing
- **Features**: Thread pools, task simulation, failure handling, performance stats
- **Example**: `java -cp target/classes com.taskmanager.MultiThreadedTaskProcessor 8 20`

### 2. Producer-Consumer Demo
- **Purpose**: Shows thread-safe data sharing
- **Features**: BlockingQueue, multiple producers/consumers, real-time monitoring
- **Example**: `java -cp target/classes com.taskmanager.ProducerConsumerDemo 10 3 2 5`

### 3. Thread-Safe Counter Demo
- **Purpose**: Compares synchronization mechanisms
- **Features**: AtomicInteger vs ReentrantLock vs synchronized, performance comparison
- **Example**: `java -cp target/classes com.taskmanager.ThreadSafeCounterDemo`

## 🎯 Key Multi-Threading Concepts Demonstrated

- **Thread Pools**: `ExecutorService` with configurable thread counts
- **Thread Safety**: `AtomicInteger`, `ReentrantLock`, `synchronized` methods
- **Producer-Consumer**: `BlockingQueue` for safe data sharing
- **Exception Handling**: Proper `InterruptedException` handling
- **Resource Management**: Graceful shutdown with timeouts

## 📊 Sample Output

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

## ⚡ Performance Tips

- **Thread Pool Size**: Start with CPU cores + 1, adjust based on workload
- **Queue Capacity**: Set based on expected throughput and memory constraints
- **Synchronization**: Use `AtomicInteger` for simple counters, `ReentrantLock` for complex logic

## 🔧 Customization

All applications accept command-line parameters:

```bash
# Task Processor: [threads] [tasks]
java -cp target/classes com.taskmanager.MultiThreadedTaskProcessor 8 20

# Producer-Consumer: [capacity] [producers] [consumers] [itemsPerProducer]
java -cp target/classes com.taskmanager.ProducerConsumerDemo 15 4 3 8
```

## 📁 Project Structure

```
src/main/java/com/taskmanager/
├── MultiThreadedTaskProcessor.java    # Main thread pool demo
├── ProducerConsumerDemo.java          # Producer-consumer pattern
├── ThreadSafeCounter.java             # Synchronization mechanisms
└── ThreadSafeCounterDemo.java         # Counter demo runner

Scripts:
├── run-multithreaded.bat              # Interactive runner
├── quick-multithreaded-setup.bat      # Quick setup
└── MULTITHREADED_README.md            # Detailed documentation
```

## 🎉 Ready to Deploy!

The application is ready to run immediately. No database setup required - it's a pure Java multi-threading demonstration that showcases:

- Concurrent task processing
- Thread-safe data structures
- Producer-consumer patterns
- Performance monitoring
- Proper resource management

Just run `run-multithreaded.bat` and start exploring multi-threading concepts!
