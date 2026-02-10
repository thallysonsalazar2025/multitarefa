package org.example;

public class MeuRunnable implements Runnable{
    @Override
    public void run() {
        Thread tr = Thread.currentThread();
        System.out.println("Thread: " + tr.getName());
    }
}
