package com.education.ztu;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main7 {

    static final int SIZE = 1_000_000;
    static final int THREADS = 5;

    static int digitSum(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] array = new int[SIZE];
        Random random = new Random();

        for (int i = 0; i < SIZE; i++) {
            array[i] = random.nextInt(1000);
        }

        System.out.println("Масив заповнено, елементів: " + array.length);

        // Однопотоковий варіант
        long startSingle = System.currentTimeMillis();

        long sumSingle = 0;
        for (int i = 0; i < array.length; i++) {
            sumSingle += digitSum(array[i]);
        }

        long endSingle = System.currentTimeMillis();

        System.out.println("Однопотоково: сума цифр = " + sumSingle);
        System.out.println("Однопотоково: час = " + (endSingle - startSingle) + " мс");

        // Багатопотоковий варіант
        long startMulti = System.currentTimeMillis();

        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        List<Future<Long>> futures = new ArrayList<>();

        int chunk = SIZE / THREADS;
        for (int t = 0; t < THREADS; t++) {
            int from = t * chunk;
            int to = (t == THREADS - 1) ? SIZE : from + chunk;
            futures.add(executor.submit(new DigitSumTask(array, from, to)));
        }

        long sumMulti = 0;
        try {
            for (Future<Long> future : futures) {
                sumMulti += future.get();
            }
        } catch (InterruptedException | ExecutionException e) {
            e.printStackTrace();
        }

        executor.shutdown();

        long endMulti = System.currentTimeMillis();

        System.out.println("Багатопотоково: сума цифр = " + sumMulti);
        System.out.println("Багатопотоково: час = " + (endMulti - startMulti) + " мс");
    }
}