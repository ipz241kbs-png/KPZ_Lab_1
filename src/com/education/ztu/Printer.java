package com.education.ztu;

public class Printer extends Thread {
    private final SharedData data;

    public Printer(SharedData data) {
        this.data = data;
    }

    @Override
    public void run() {
        try {
            while (true) {
                String line = data.take();
                if (line.equals("exit")) {
                    System.out.println("Printer завершує роботу.");
                    return;
                }
                System.out.println("Printer: " + line);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}