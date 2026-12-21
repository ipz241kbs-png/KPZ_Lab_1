package com.education.ztu;

public class Main {
    public static void main(String[] args) {
        MyThread thread = new MyThread();
        System.out.println("Стан потоку після створення: " + thread.getState());

        thread.start();
        System.out.println("Стан потоку після start(): " + thread.getState());

        System.out.println("Ім'я потоку: " + thread.getName());
        System.out.println("Пріоритет: " + thread.getPriority());
        System.out.println("Чи живий: " + thread.isAlive());
        System.out.println("Чи демон: " + thread.isDaemon());

        thread.setName("MyFirstThread");
        thread.setPriority(Thread.MAX_PRIORITY);

        System.out.println("Нове ім'я потоку: " + thread.getName());
        System.out.println("Новий пріоритет: " + thread.getPriority());

        try {
            thread.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Стан потоку після join(): " + thread.getState());

        Thread mainThread = Thread.currentThread();
        System.out.println("Ім'я головного потоку: " + mainThread.getName());
        System.out.println("Пріоритет головного потоку: " + mainThread.getPriority());
    }
}