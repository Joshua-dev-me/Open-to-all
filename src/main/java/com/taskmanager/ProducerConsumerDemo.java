package com.taskmanager;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Producer-Consumer pattern demonstration using BlockingQueue
 * This shows how multiple threads can safely share data
 */
public class ProducerConsumerDemo {
    
    private final BlockingQueue<String> queue;
    private final AtomicInteger producedCount = new AtomicInteger(0);
    private final AtomicInteger consumedCount = new AtomicInteger(0);
    private volatile boolean running = true;
    
    public ProducerConsumerDemo(int queueCapacity) {
        this.queue = new ArrayBlockingQueue<>(queueCapacity);
    }
    
    /**
     * Producer thread that adds items to the queue
     */
    public class Producer implements Runnable {
        private final String producerName;
        private final int itemsToProduce;
        
        public Producer(String producerName, int itemsToProduce) {
            this.producerName = producerName;
            this.itemsToProduce = itemsToProduce;
        }
        
        @Override
        public void run() {
            try {
                for (int i = 1; i <= itemsToProduce && running; i++) {
                    String item = producerName + "-Item-" + i;
                    queue.put(item); // Blocks if queue is full
                    producedCount.incrementAndGet();
                    System.out.println(Thread.currentThread().getName() + " produced: " + item);
                    
                    // Simulate some work
                    Thread.sleep(100 + (int)(Math.random() * 200));
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(Thread.currentThread().getName() + " producer interrupted");
            }
        }
    }
    
    /**
     * Consumer thread that removes items from the queue
     */
    public class Consumer implements Runnable {
        private final String consumerName;
        
        public Consumer(String consumerName) {
            this.consumerName = consumerName;
        }
        
        public String getConsumerName() {
            return consumerName;
        }
        
        @Override
        public void run() {
            try {
                while (running) {
                    String item = queue.take(); // Blocks if queue is empty
                    consumedCount.incrementAndGet();
                    System.out.println(Thread.currentThread().getName() + " consumed: " + item);
                    
                    // Simulate processing time
                    Thread.sleep(150 + (int)(Math.random() * 300));
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.println(Thread.currentThread().getName() + " consumer interrupted");
            }
        }
    }
    
    /**
     * Run the producer-consumer demo
     */
    public void runDemo(int numProducers, int numConsumers, int itemsPerProducer) {
        System.out.println("=== Producer-Consumer Demo ===");
        System.out.println("Queue capacity: " + queue.remainingCapacity() + queue.size());
        System.out.println("Producers: " + numProducers + ", Consumers: " + numConsumers);
        System.out.println("Items per producer: " + itemsPerProducer);
        System.out.println();
        
        ExecutorService executor = Executors.newFixedThreadPool(numProducers + numConsumers);
        
        try {
            // Start consumers
            for (int i = 1; i <= numConsumers; i++) {
                executor.submit(new Consumer("Consumer-" + i));
            }
            
            // Start producers
            for (int i = 1; i <= numProducers; i++) {
                executor.submit(new Producer("Producer-" + i, itemsPerProducer));
            }
            
            // Wait for all producers to finish
            Thread.sleep(itemsPerProducer * numProducers * 200 + 1000);
            
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            running = false;
            executor.shutdownNow();
        }
        
        // Print final statistics
        System.out.println("\n=== Final Statistics ===");
        System.out.println("Items produced: " + producedCount.get());
        System.out.println("Items consumed: " + consumedCount.get());
        System.out.println("Items remaining in queue: " + queue.size());
    }
    
    public static void main(String[] args) {
        int queueCapacity = 10;
        int numProducers = 3;
        int numConsumers = 2;
        int itemsPerProducer = 5;
        
        // Parse command line arguments
        if (args.length >= 1) queueCapacity = Integer.parseInt(args[0]);
        if (args.length >= 2) numProducers = Integer.parseInt(args[1]);
        if (args.length >= 3) numConsumers = Integer.parseInt(args[2]);
        if (args.length >= 4) itemsPerProducer = Integer.parseInt(args[3]);
        
        ProducerConsumerDemo demo = new ProducerConsumerDemo(queueCapacity);
        demo.runDemo(numProducers, numConsumers, itemsPerProducer);
    }
}
