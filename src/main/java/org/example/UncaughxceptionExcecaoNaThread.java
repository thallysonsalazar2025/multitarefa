package org.example;

public class UncaughxceptionExcecaoNaThread {
    static void main(String[] args) throws InstantiationException, IllegalAccessException {
        Thread thread = new Thread(new Runnable() {

            @Override
            public void run() {
                System.out.println("Thread running  " + Thread.currentThread().getName());
                throw new RuntimeException("Internal Exception");

            }
        });
        thread.setName("Second thread Ex");

        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread t, Throwable e) {
                System.out.println("Um erro critico foi encontrado:  " +
                        t.getName() + " " +
                        e.getMessage());

            }
        });
        thread.start();
    }
}

