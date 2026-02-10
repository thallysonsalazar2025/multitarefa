package org.example;

import java.util.concurrent.*;
//todo ajuda a fazer controle da concorrencia e do paralelismo
public class CountDownLatch_1 {
    private static CountDownLatch latch = new CountDownLatch(3);
    private static  volatile int i = 0;

    static void main() {
        ScheduledExecutorService scheduleService = Executors.newScheduledThreadPool(3);

        //todo crio uma thead que ira incrementar o valor até o valor ser 8
        Runnable t1 = () -> {
            latch.countDown();
            String name = Thread.currentThread().getName();
            System.out.println(name);
            int iOPS = 0;
            for (int i = 0; iOPS <= 8; iOPS++) {
                System.out.println("O valor de iOP é: " + iOPS);

            }
        };

        Runnable t2 = () -> {
            String name = Thread.currentThread().getName();
            System.out.println(name);
            try {
                await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };
        Runnable t3 = () -> {
            String name = Thread.currentThread().getName();
            System.out.println(name);
            try {
                await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            //todo ao chegar no limite de execução da thread o countdow reinicia a contagem
            latch.countDown();
        };
        Runnable t4 = () -> {
            String name = Thread.currentThread().getName();
            System.out.println(name);
            try {
                await();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Fim da execução: ");
            scheduleService.shutdown();
        };

        scheduleService.scheduleAtFixedRate(t1,0, 1, TimeUnit.SECONDS);
        scheduleService.scheduleAtFixedRate(t2,0, 1, TimeUnit.SECONDS);
        scheduleService.scheduleAtFixedRate(t3,0, 1, TimeUnit.SECONDS);
        scheduleService.scheduleAtFixedRate(t4,0, 1, TimeUnit.SECONDS);
        System.out.println("scheduleService");

    }

    public static void await() throws InterruptedException, RuntimeException {
        try {
           latch.await(500, TimeUnit.MILLISECONDS);

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}