package com.education.ztu;

public class ProgressionRunnable2 implements Runnable {

    private static int result = 1;

    private static boolean printNext() {
        synchronized (ProgressionRunnable2.class) {
            if (result > 100) {
                return false;
            }
            System.out.print(result + " ");
            result++;
            return true;
        }
    }

    @Override
    public void run() {
        while (printNext()) {
            try {
                Thread.sleep(200);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}