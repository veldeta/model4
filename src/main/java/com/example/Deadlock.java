package com.example;

public class Deadlock {

    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            synchronized (lock1) {
                System.out.println("Поток 1: удерживает lock1...");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Поток 1: пытается получить lock2...");
                synchronized (lock2) {
                    System.out.println("Поток 1: получил lock2!");
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            synchronized (lock2) {
                System.out.println("Поток 2: удерживает lock2...");
                try {
                    Thread.sleep(100);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("Поток 2: пытается получить lock1...");
                synchronized (lock1) {
                    System.out.println("Поток 2: получил lock1!");
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}
