package com.education.ztu;

public class ProgressionRunnable2 extends AbstractProgression {
    private static int result = 1;

    @Override
    protected boolean printNext() {
        synchronized (ProgressionRunnable2.class) {
            if (result > 100) {
                return false;
            }
            System.out.print(result + " ");
            result++;
            return true;
        }
    }
}