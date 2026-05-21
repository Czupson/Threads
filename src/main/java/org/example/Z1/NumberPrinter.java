package org.example.Z1;

public class NumberPrinter implements Runnable {
    private final int threadId;
    public NumberPrinter(int threadId) {
        this.threadId = threadId;
    }

    @Override
    public void run() {
        System.out.println("Thread " + threadId + " started");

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

