package com.education.ztu;

import java.util.Scanner;

public class Reader extends Thread {
    private final SharedData data;

    public Reader(SharedData data) {
        this.data = data;
    }

    @Override
    public void run() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Введіть рядок (exit для завершення):");
            String line = scanner.nextLine();

            synchronized (data) {
                data.text = line;
                data.ready = true;
                if (line.equals("exit")) {
                    data.finished = true;
                }
                data.notify();
            }

            if (line.equals("exit")) {
                break;
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}