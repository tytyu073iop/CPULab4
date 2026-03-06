package org.example;

import java.util.concurrent.Callable;

import static org.example.Main.isPrime;

public class ComputingThread implements Callable<Integer> {

    int min;
    int max;

    ComputingThread(int min, int max) {
        this.min = min;
        this.max = max;
    }

    @Override
    public Integer call() {
        int counter = 0;

        for (int i = min; i < max; i++) {
            if (isPrime(i)) {
                counter++;
            }
        }

        return counter;
    }

}