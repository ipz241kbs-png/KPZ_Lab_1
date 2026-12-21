package com.education.ztu;

public class Main6 {
    public static void main(String[] args) {
        SharedData data = new SharedData();

        Reader reader = new Reader(data);
        Printer printer = new Printer(data);

        printer.start();
        reader.start();
    }
}