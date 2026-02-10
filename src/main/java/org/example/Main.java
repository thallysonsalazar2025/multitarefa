package org.example;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new Runnable() {



            @Override
            public void run() {
                //metodo que identifica qual é a thread atual
                Thread thread = Thread.currentThread();
                System.out.println("Thread running  "+ thread.getName());
                System.out.println("Thread running  "+ Thread.currentThread().getPriority());

            }

        });

        thread.start();

    }
}
