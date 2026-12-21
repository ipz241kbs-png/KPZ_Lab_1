package com.education.ztu;

public class SharedData {
    private String text;
    private boolean ready = false;

    public synchronized void put(String line) {
        text = line;
        ready = true;
        notify();
    }

    public synchronized String take() throws InterruptedException {
        while (!ready) {
            wait();
        }
        ready = false;
        return text;
    }
}