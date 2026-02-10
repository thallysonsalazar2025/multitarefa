package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
//todo a classe ReadWriteLock,  ajuda a fazer controle do paralelismo evitando que
// uma operação de escrita seja sob-escrita realizando um bloqueio
// em quanto existir uma operação de escrita em execução, até que ela seja finalizada apenas ela sera executada
// e operações de leitura podem co existir porém não são executadas quando existir operações executadas ao mesmo tempo
public class ReentrantReadWriteLock_1{
    private static int i = -1;

    private static ReadWriteLock lock = new ReentrantReadWriteLock();

    public static void main(String[] args) {
        ExecutorService executor = Executors.newCachedThreadPool();

        Runnable r1 = () -> {
            Lock writeLock = lock.writeLock();
            writeLock.lock();
            String name = Thread.currentThread().getName();
            System.out.println(name + " - Escrevendo: " + i);
            i++;
            System.out.println(name + " - Escrito: " + i);
            writeLock.unlock();
        };
        Runnable r2 = () -> {
            Lock readLock = lock.readLock();
            readLock.lock();
            System.out.println("Lendo: " + i);
            System.out.println("Lido: " + i);
            readLock.unlock();
        };

        for (int i = 0; i < 6; i++) {
            executor.execute(r1);
            executor.execute(r2);
        }

        executor.shutdown();
    }

}
