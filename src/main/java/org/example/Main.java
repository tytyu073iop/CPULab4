package org.example;

import java.util.ArrayList;
import java.util.concurrent.*;

public class Main {
    public static void main() throws ExecutionException, InterruptedException {
        //single thread
        for (int i = 1_000_000; i <= 100_000_000; i *= 10) {
            System.out.println("Starting single threaded job");
            long start = System.currentTimeMillis();
            int count = 0;
            for (int j = 2; j <= i; j++) {
                if (isPrime(j)) {
                    count++;
                }
            }
            long end = System.currentTimeMillis();
            System.out.printf("there was: %d primes; ", count);
            System.out.printf("Single threaded was computing for: %.3f seconds\n", (end - start) / 1000.0);
        }

        // multithreaded
        for (int coresNum = 2; coresNum <= 4; coresNum *= 2) {
            for (int i = 1_000_000; i <= 100_000_000; i *= 10) {
                long start = System.currentTimeMillis();
                ExecutorService executor = Executors.newFixedThreadPool(coresNum);
                ArrayList<Future<Integer>> results = new ArrayList<>();

                for (int j = 2; j <= i;) {
                    ComputingThread oneTask = new ComputingThread(j, j + 100_000 > i ? i + 1 : j + 100_000);
                    j += 100_000;
                    Future<Integer> oneResult = executor.submit(oneTask);
                    results.add(oneResult);  // Save the Future representing the (future) result.
                }

                int sum = 0;
                for (Future<Integer> result : results) {
                    sum += result.get();
                }

                long end = System.currentTimeMillis();
                System.out.printf("Job was for %d threads\n", coresNum);
                System.out.printf("there was: %d primes\n", sum);
                System.out.printf("Time took: %.3f seconds\n\n", (end - start) / 1000.0);
            }
        }
    }

    public static boolean isPrime(int x) {
        assert x > 1;
        int top = (int)Math.sqrt(x);
        for (int i = 2; i <= top; i++)
            if ( x % i == 0 )
                return false;
        return true;
    }
}
