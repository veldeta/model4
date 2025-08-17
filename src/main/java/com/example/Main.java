package com.example;

public class Main {

    private static final Object lock = new Object();
    private volatile static boolean isWorking = true;

    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            while( true ){
                synchronized (lock) {
                    while(!isWorking){
                        try {
                            lock.wait();
                        } catch (InterruptedException ex) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print(1);
                    isWorking = false;
                    lock.notifyAll();
                }
            }
        });

        Thread thread2 = new Thread(() -> {
            while( true ){
                synchronized (lock) {
                    while(isWorking){
                        try {
                            lock.wait();
                        } catch (InterruptedException ex) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    System.out.print(2);
                    isWorking = true;
                    lock.notifyAll();
                }
            }
        });

        thread1.start();
        thread2.start();
    }
}