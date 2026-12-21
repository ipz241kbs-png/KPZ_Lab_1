package com.education.ztu;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Main7 {
    static final int SIZE = 1000000;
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
        int[] array = createArray(SIZE);
        System.out.println("Масив заповнено, елементів: " + array.length);
        sumSingleThread(array);
        sumMultiThread(array);
    }

    static int[] createArray(int size) {
        int[] array = new int[size];
        Random random = new Random();
        for (int i = 0; i < size; i++) {
            array[i] = random.nextInt(1000);
        }
        return array;
    }

    static void sumSingleThread(int[] array) {
        long start = System.currentTimeMillis();
        long sum = 0L;
        for (int value : array) {
            sum += digitSum(value);
        }
        long end = System.currentTimeMillis();
        System.out.println("Однопотоково: сума цифр = " + sum);
        System.out.println("Однопотоково: час = " + (end - start) + " мс");
    }

    static void sumMultiThread(int[] array) {
        long start = System.currentTimeMillis();
        ExecutorService executor = Executors.newFixedThreadPool(THREADS);
        List<Future<Long>> futures = new ArrayList<>();
        int chunk = array.length / THREADS;

        for (int t = 0; t < THREADS; t++) {
            int from = t * chunk;
            int to = (t == THREADS - 1) ? array.length : from + chunk;
            futures.add(executor.submit(new DigitSumTask(array, from, to)));
        }

        long sum = 0L;
        try {
            for (Future<Long> future : futures) {
                sum += future.get();
            }
        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        } finally {
            executor.shutdown();
        }

        long end = System.currentTimeMillis();
        System.out.println("Багатопотоково: сума цифр = " + sum);
        System.out.println("Багатопотоково: час = " + (end - start) + " мс");
    }
}