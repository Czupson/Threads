package org.example.Z3;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(1, 2, 3, 4, 5,
                6, 7, 8, 9, 10,
                11, 12, 13, 14, 15,
                16, 17, 18, 19, 20);

        ExecutorService executor = Executors.newFixedThreadPool(4);

        List<Future<BigInteger>> futures = new ArrayList<>();

        for (Integer number : numbers) {
            Future<BigInteger> future = executor.submit(new FactorialTask(number));
            futures.add(future);
        }
        System.out.println("Results: ");

        for (int i = 0; i < numbers.size(); i++) {
            try{
                BigInteger result = futures.get(i).get();

                System.out.println(numbers.get(i) + "! = " + result);
            }catch (Exception e) {
                e.printStackTrace();
            }
        }
        executor.shutdown();
    }
}
