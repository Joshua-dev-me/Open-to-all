package com.taskmanager;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Multi-threaded Task Processor - A simple demonstration of Java multi-threading
 * This application processes tasks concurrently using a thread pool
 */
public class MultiThreadedTaskProcessor {
    
    private final ExecutorService executorService;
    private final AtomicInteger completedTasks = new AtomicInteger(0);
    private final AtomicInteger failedTasks = new AtomicInteger(0);
    private final List<String> results = new ArrayList<>();
    private final Object resultsLock = new Object();
    
    public MultiThreadedTaskProcessor(int threadPoolSize) {
        this.executorService = Executors.newFixedThreadPool(threadPoolSize);
    }
    
    /**
     * Represents a task that can be processed
     */
    public static class Task {
        private final int id;
        private final String name;
        private final int processingTime; // in milliseconds
        
        public Task(int id, String name, int processingTime) {
            this.id = id;
            this.name = name;
            this.processingTime = processingTime;
        }
        
        public int getId() { return id; }
        public String getName() { return name; }
        public int getProcessingTime() { return processingTime; }
        
        @Override
        public String toString() {
            return String.format("Task{id=%d, name='%s', time=%dms}", id, name, processingTime);
        }
    }
    
    /**
     * Processes a single task
     */
    public void processTask(Task task) {
        try {
            System.out.println(Thread.currentThread().getName() + " starting: " + task);
            
            // Simulate work by sleeping
            Thread.sleep(task.getProcessingTime());
            
            // Simulate occasional failures (10% chance)
            if (new Random().nextDouble() < 0.1) {
                throw new RuntimeException("Simulated processing failure for task " + task.getId());
            }
            
            String result = String.format("Task %d completed successfully in %dms", 
                                        task.getId(), task.getProcessingTime());
            
            synchronized (resultsLock) {
                results.add(result);
            }
            
            completedTasks.incrementAndGet();
            System.out.println(Thread.currentThread().getName() + " completed: " + task);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Task " + task.getId() + " was interrupted");
            failedTasks.incrementAndGet();
        } catch (RuntimeException e) {
            System.err.println("Task " + task.getId() + " failed: " + e.getMessage());
            failedTasks.incrementAndGet();
        }
    }
    
    /**
     * Submits a task for processing
     */
    public Future<?> submitTask(Task task) {
        return executorService.submit(() -> processTask(task));
    }
    
    /**
     * Submits multiple tasks for processing
     */
    public List<Future<?>> submitTasks(List<Task> tasks) {
        List<Future<?>> futures = new ArrayList<>();
        for (Task task : tasks) {
            futures.add(submitTask(task));
        }
        return futures;
    }
    
    /**
     * Waits for all submitted tasks to complete
     */
    public void waitForCompletion(List<Future<?>> futures) {
        for (Future<?> future : futures) {
            try {
                future.get(); // Wait for completion
            } catch (InterruptedException | ExecutionException e) {
                System.err.println("Error waiting for task completion: " + e.getMessage());
            }
        }
    }
    
    /**
     * Shuts down the executor service
     */
    public void shutdown() {
        executorService.shutdown();
        try {
            if (!executorService.awaitTermination(60, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
            }
        } catch (InterruptedException e) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
    
    /**
     * Gets processing statistics
     */
    public void printStatistics() {
        System.out.println("\n=== Processing Statistics ===");
        System.out.println("Completed tasks: " + completedTasks.get());
        System.out.println("Failed tasks: " + failedTasks.get());
        System.out.println("Total tasks: " + (completedTasks.get() + failedTasks.get()));
        
        synchronized (resultsLock) {
            System.out.println("\n=== Results ===");
            for (String result : results) {
                System.out.println(result);
            }
        }
    }
    
    /**
     * Creates sample tasks for demonstration
     */
    public static List<Task> createSampleTasks(int count) {
        List<Task> tasks = new ArrayList<>();
        Random random = new Random();
        
        for (int i = 1; i <= count; i++) {
            String taskName = "Task-" + i;
            int processingTime = 1000 + random.nextInt(3000); // 1-4 seconds
            tasks.add(new Task(i, taskName, processingTime));
        }
        
        return tasks;
    }
    
    public static void main(String[] args) {
        System.out.println("=== Multi-Threaded Task Processor Demo ===\n");
        
        // Configuration
        int threadPoolSize = 4;
        int taskCount = 10;
        
        // Parse command line arguments if provided
        if (args.length >= 1) {
            threadPoolSize = Integer.parseInt(args[0]);
        }
        if (args.length >= 2) {
            taskCount = Integer.parseInt(args[1]);
        }
        
        System.out.println("Thread pool size: " + threadPoolSize);
        System.out.println("Number of tasks: " + taskCount);
        System.out.println();
        
        // Create processor
        MultiThreadedTaskProcessor processor = new MultiThreadedTaskProcessor(threadPoolSize);
        
        try {
            // Create sample tasks
            List<Task> tasks = createSampleTasks(taskCount);
            
            // Submit all tasks
            long startTime = System.currentTimeMillis();
            List<Future<?>> futures = processor.submitTasks(tasks);
            
            // Wait for all tasks to complete
            processor.waitForCompletion(futures);
            long endTime = System.currentTimeMillis();
            
            // Print results
            processor.printStatistics();
            System.out.println("\nTotal processing time: " + (endTime - startTime) + "ms");
            
        } finally {
            // Always shutdown the executor
            processor.shutdown();
        }
        
        System.out.println("\n=== Demo completed ===");
    }
}
