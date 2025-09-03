package com.taskmanager;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Demo application for ThreadSafeCounter showing different synchronization approaches
 */
public class ThreadSafeCounterDemo {
    
    private static final int NUM_THREADS = 10;
    private static final int OPERATIONS_PER_THREAD = 1000;
    
    public static void main(String[] args) {
        System.out.println("=== Thread-Safe Counter Demo ===");
        System.out.println("Threads: " + NUM_THREADS);
        System.out.println("Operations per thread: " + OPERATIONS_PER_THREAD);
        System.out.println("Total expected operations: " + (NUM_THREADS * OPERATIONS_PER_THREAD));
        System.out.println();
        
        ThreadSafeCounter counter = new ThreadSafeCounter();
        ExecutorService executor = Executors.newFixedThreadPool(NUM_THREADS);
        
        long startTime = System.currentTimeMillis();
        
        // Submit tasks for each synchronization method
        for (int i = 0; i < NUM_THREADS; i++) {
            final int threadId = i;
            
            // Atomic operations
            executor.submit(() -> {
                for (int j = 0; j < OPERATIONS_PER_THREAD; j++) {
                    counter.incrementAtomic();
                }
                System.out.println("Thread " + threadId + " completed atomic operations");
            });
            
            // Locked operations
            executor.submit(() -> {
                for (int j = 0; j < OPERATIONS_PER_THREAD; j++) {
                    counter.incrementLocked();
                }
                System.out.println("Thread " + threadId + " completed locked operations");
            });
            
            // Synchronized operations
            executor.submit(() -> {
                for (int j = 0; j < OPERATIONS_PER_THREAD; j++) {
                    counter.incrementSynchronized();
                }
                System.out.println("Thread " + threadId + " completed synchronized operations");
            });
        }
        
        // Wait for all tasks to complete
        executor.shutdown();
        try {
            if (!executor.awaitTermination(60, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
        
        long endTime = System.currentTimeMillis();
        
        // Print results
        counter.printStatistics();
        System.out.println("\nTotal execution time: " + (endTime - startTime) + "ms");
        
        // Verify correctness
        int expectedValue = NUM_THREADS * OPERATIONS_PER_THREAD;
        System.out.println("\n=== Verification ===");
        System.out.println("Expected value: " + expectedValue);
        System.out.println("Atomic counter correct: " + (counter.getAtomicValue() == expectedValue));
        System.out.println("Locked counter correct: " + (counter.getLockedValue() == expectedValue));
        System.out.println("Synchronized counter correct: " + (counter.getSynchronizedValue() == expectedValue));
    }
}
