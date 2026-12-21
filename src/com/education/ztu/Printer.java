package com.education.ztu;

public class Printer extends Thread {
    private final SharedData data;

    public Printer(SharedData data) {
        this.data = data;
    }

    @Override
    public void run() {
        while (true) {
            synchronized (data) {
                while (!data.ready) {
                    try {
                        data.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        return;
                    }
                }

                if (data.finished) {
                    System.out.println("Printer завершує роботу.");
                    return;
                }

                System.out.println("Printer: " + data.text);
                data.ready = false;
            }
        }
    }
}