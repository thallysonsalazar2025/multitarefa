package org.example;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Sincronizar colecoes

public class Syncronized_Colecoes {
    private static List<String> lista = new ArrayList<>();
    static void main() throws InterruptedException {
        //Criando lista sincronizada usando o método syncronizedList da collection do java

        lista = Collections.synchronizedList(lista);

        MeuRunnable runabMeuRunnable = new MeuRunnable();

        Thread t0  = new Thread(runabMeuRunnable);
        Thread t1  = new Thread(runabMeuRunnable);
        Thread t2  = new Thread(runabMeuRunnable);

        t0.start();
        t1.start();
        t2.start();
        Thread.sleep(500);
        System.out.println(lista);

    }
    static class MeuRunnable implements Runnable{

        @Override
        public void run() {
            Thread thread = Thread.currentThread();
            lista.add("OLa mundo");
            System.out.println("Thread entrou na lista: "+  thread.getName());

        }
    }
}
