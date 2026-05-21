package org.example.Z2;

public class SumWorker implements Runnable {
    private final int[] array;
    private final int start;
    private final int end;
    private final long[] partialSums;
    private final int workerId;

    public SumWorker(int[] array, int start, int end, long[] partialSums, int workerId) {
        this.array = array;
        this.start = start;
        this.end = end;
        this.partialSums = partialSums;
        this.workerId = workerId;
    }
    @Override
    public void run() {
        long localSum = 0;

        for (int i = start; i < end; i++) {
            localSum += array[i];
        }
        partialSums[workerId] = localSum;
    }
}
