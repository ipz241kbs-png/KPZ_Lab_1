package com.education.ztu;

public class ProgressionRunnable extends AbstractProgression {
    private static int result = 1;

    @Override
    protected synchronized boolean printNext() {
        if (result > 100) {
            return false;
        }
        System.out.print(result + " ");
        result++;
        return true;
    }
}