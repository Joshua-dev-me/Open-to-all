package com.taskmanager;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Thread-safe counter demonstrating different synchronization mechanisms
 */
public class ThreadSafeCounter {
    
    // Using AtomicInteger for thread-safe operations
    private final AtomicInteger atomicCounter = new AtomicInteger(0);
    
    // Using ReentrantLock for explicit locking
    private final ReentrantLock lock = new ReentrantLock();
    private int lockedCounter = 0;
    
    // Using synchronized methods
    private int synchronizedCounter = 0;
    
    // Performance tracking
    private final AtomicLong atomicOperations = new AtomicLong(0);
    private final AtomicLong lockedOperations = new AtomicLong(0);
    private final AtomicLong synchronizedOperations = new AtomicLong(0);
    
    /**
     * Increment using AtomicInteger (lock-free)
     */
    public int incrementAtomic() {
        atomicOperations.incrementAndGet();
        return atomicCounter.incrementAndGet();
    }
    
    /**
     * Get atomic counter value
     */
    public int getAtomicValue() {
        return atomicCounter.get();
    }
    
    /**
     * Increment using ReentrantLock
     */
    public int incrementLocked() {
        lock.lock();
        try {
            lockedOperations.incrementAndGet();
            return ++lockedCounter;
        } finally {
            lock.unlock();
        }
    }
    
    /**
     * Get locked counter value
     */
    public int getLockedValue() {
        lock.lock();
        try {
            return lockedCounter;
        } finally {
            lock.unlock();
        }
    }
    
    /**
     * Increment using synchronized method
     */
    public synchronized int incrementSynchronized() {
        synchronizedOperations.incrementAndGet();
        return ++synchronizedCounter;
    }
    
    /**
     * Get synchronized counter value
     */
    public synchronized int getSynchronizedValue() {
        return synchronizedCounter;
    }
    
    /**
     * Reset all counters
     */
    public void reset() {
        atomicCounter.set(0);
        lock.lock();
        try {
            lockedCounter = 0;
        } finally {
            lock.unlock();
        }
        synchronized (this) {
            synchronizedCounter = 0;
        }
        atomicOperations.set(0);
        lockedOperations.set(0);
        synchronizedOperations.set(0);
    }
    
    /**
     * Get performance statistics
     */
    public void printStatistics() {
        System.out.println("=== Counter Statistics ===");
        System.out.println("Atomic counter: " + getAtomicValue() + " (operations: " + atomicOperations.get() + ")");
        System.out.println("Locked counter: " + getLockedValue() + " (operations: " + lockedOperations.get() + ")");
        System.out.println("Synchronized counter: " + getSynchronizedValue() + " (operations: " + synchronizedOperations.get() + ")");
    }
}
