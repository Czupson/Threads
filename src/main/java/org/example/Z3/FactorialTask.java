package org.example.Z3;

import java.math.BigInteger;
import java.util.concurrent.Callable;
import java.util.concurrent.ThreadLocalRandom;

public class FactorialTask implements Callable<BigInteger> {
    private final int number;

    public FactorialTask(int number) {
        this.number = number;
    }
    @Override
    public BigInteger call() throws Exception {
        Thread.sleep(ThreadLocalRandom.current().nextInt(100, 501));

        BigInteger result = BigInteger.ONE;

        for (int i = 2; i <= number; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }
}
