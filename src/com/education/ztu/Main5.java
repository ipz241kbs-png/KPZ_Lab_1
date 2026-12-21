package com.education.ztu;

public class Main5 {
    public static void main(String[] args) {
        ProgressionRunnable2 task = new ProgressionRunnable2();

        Thread t1 = new Thread(task, "Потік-1");
        Thread t2 = new Thread(task, "Потік-2");
        Thread t3 = new Thread(task, "Потік-3");

        t1.start();
        t2.start();
        t3.start();
    }
}