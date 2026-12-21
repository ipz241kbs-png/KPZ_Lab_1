package com.education.ztu;

import java.util.concurrent.Callable;

public class DigitSumTask implements Callable<Long> {
    private final int[] array;
    private final int from;
    private final int to;

    public DigitSumTask(int[] array, int from, int to) {
        this.array = array;
        this.from = from;
        this.to = to;
    }

    @Override
    public Long call() {
        long sum = 0;
        for (int i = from; i < to; i++) {
            sum += Main7.digitSum(array[i]);
        }
        return sum;
    }
}