package org.example.Z1;

import java.util.concurrent.atomic.AtomicInteger;

public class NumberPrinter implements Runnable {
    private final int threadId;
    private static int counter = 0;
    private static final AtomicInteger atomicCounter = new AtomicInteger(0);

    public static int getCounter() {
        return counter;
    }

    public static int getAtomicCounter() {
        return atomicCounter.get();
    }

    public NumberPrinter(int threadId) {
        this.threadId = threadId;
    }

    @Override
    public void run() {

        for (int i = 0; i < 100000; i++) {
            counter++;
        }

        int currentValue = atomicCounter.incrementAndGet();

        System.out.println("Thread " + threadId + " started");
        System.out.println("Thread " + threadId +
                " started. Counter = " + counter);
        System.out.println("Thread " + threadId +
                " started. Counter = " + currentValue);

        for (int i = 1; i <= 10; i++) {
            System.out.println("Thread " + threadId + ": " + i);

            try{
                Thread.sleep(100);
            }catch(InterruptedException e){
                System.out.println("Thread " + threadId + " was interrupted");
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("Thread " + threadId + " finished");
    }
}

