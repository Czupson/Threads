package org.example.Z1;

public class Main {
    public static void main(String[] args) {
        int numberOfThreads = 5;
        Thread[] threads = new Thread[numberOfThreads];

        for (int i = 0; i < numberOfThreads; i++){
            threads[i] = new Thread(new NumberPrinter(i + 1));
            threads[i].start();
        }
        for (Thread thread : threads){
            try{
                thread.join();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        System.out.println("All threads have finished execution");
        System.out.println("Counter: " + NumberPrinter.getCounter());
        System.out.println("Atomic Counter: " + NumberPrinter.getAtomicCounter());
    }
}
