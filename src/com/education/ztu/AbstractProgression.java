package com.education.ztu;

public abstract class AbstractProgression implements Runnable {
    protected abstract boolean printNext();

    @Override
    public void run() {
        while (printNext()) {
            try {
                Thread.sleep(200L);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}