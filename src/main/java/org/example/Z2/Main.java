package org.example.Z2;

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int arraySize = 1_000_000;
        int numberOfThreads = 4;

        int[] numbers = new int[arraySize];
        Random random = new Random();

        for (int i = 0; i < arraySize; i++) {
            numbers[i] = random.nextInt(100);
        }

        //Sequential version
        long sequentialStart = System.nanoTime();
        long sequentialSum = 0;

        for (int number : numbers) {
            sequentialSum += number;
        }
        long sequentialEnd = System.nanoTime();

        //Multithreaded version
        long parallelStart = System.nanoTime();
        long[] partialSums = new long[numberOfThreads];
        Thread[] threads = new Thread[numberOfThreads];

        int chunkSize = arraySize / numberOfThreads;

        for (int i = 0; i < numberOfThreads; i++) {
            int start = i * chunkSize;
            int end = (i == numberOfThreads - 1) ? arraySize : start + chunkSize;

            threads[i] = new Thread(new SumWorker(
                    numbers,
                    start,
                    end,
                    partialSums,
                    i
            ));
            threads[i].start();
        }

        for (Thread thread : threads) {
            try{
                thread.join();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }

        long parallelSum = 0;

        for (long partialSum : partialSums) {
            parallelSum += partialSum;
        }
        long parallelEnd = System.nanoTime();

        System.out.println("Sequential sum: " + sequentialSum);
        System.out.println("Parallel sum:   " + parallelSum);

        System.out.println();

        System.out.printf(
                "Sequential time: %.3f ms%n",
                (sequentialEnd - sequentialStart) / 1_000_000.0
        );

        System.out.printf(
                "Parallel time:   %.3f ms%n",
                (parallelEnd - parallelStart) / 1_000_000.0
        );

        System.out.println();

        if (sequentialSum == parallelSum) {
            System.out.println("Results are correct.");
        } else {
            System.out.println("Results do not match.");
        }
    }
}
