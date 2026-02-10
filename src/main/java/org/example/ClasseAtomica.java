package org.example;

import java.util.concurrent.atomic.AtomicInteger;

public class ClasseAtomica {
    //todo AtomicInteger

    // faz uma operaçao atomica atravez do metodo incrementAndGet
    // ou seja ao chamar esse método uma thread não atrapalha outra

    //todo  AtomicLong

    // tem o mesmo comportamento do anterior mas com tamanho maior

    // todo AtomicBoolean

    //  tem varios métodos dentro dele possibilitando
    // fazer a comparação a partir do campo boolean e gera um método atomico

    //todo AtomicReference<Object>
    // Permite fazer a referencia para um objeto e realizar operações de comparações e etc

    static AtomicInteger i = new AtomicInteger();

    static void main() {
        MeuRunnable runnable = new MeuRunnable();

        Thread t0 = new Thread(runnable);
        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);

        t0.start();
        t1.start();
        t2.start();
    }



    public static class MeuRunnable implements Runnable {
        @Override
        public synchronized void run() {
            String name = Thread.currentThread().getName();
            System.out.println(name + ":" + i.incrementAndGet());

        }
    }
}
