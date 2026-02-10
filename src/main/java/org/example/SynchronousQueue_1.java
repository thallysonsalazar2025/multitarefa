package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

//todo a Classe SynchronousQueue faz o gerenciamento entre filas de forma sincrona
// para essa execução ser realizada com sucesso
// é sempre esperado que a execução tenha uma thread de input e outra de output
// se caso tenha apenas 1 dessas operações a que é presente ficara aguardando a outra...
// SynchronousQueue sincroniza produtor e consumidor no ato
public class SynchronousQueue_1 {
    public static ExecutorService executors = Executors.newFixedThreadPool(3);
    private static SynchronousQueue<String> QUEUE_SYNCHRONOUS = new SynchronousQueue<>();

    static void main() {

        Runnable t1 = () -> {
            String nameThread = Thread.currentThread().getName();
            publisher();
            System.out.println("Thread Executada: " + nameThread);
        };

        Runnable t2 = () -> {
            String nameThread = Thread.currentThread().getName();
            String response = getQueue();
            System.out.println("Thread Executada primeira thread tem o valor de " + response +
                    " A segunda thread foi executada seu nome é:  "+ nameThread);
        };
        executors.submit(t1, TimeUnit.SECONDS);
        executors.submit(t2, TimeUnit.SECONDS);
//        executors.shutdown();
    }

    private static String getQueue() {
        try {
            return QUEUE_SYNCHRONOUS.take();
        }catch (InterruptedException e){
            Thread.currentThread().interrupt();
            e.getStackTrace();
            return "Erro no fluxo!!!######";
        }
    }

    private static void publisher() {
        try {
            QUEUE_SYNCHRONOUS.put("Sucesso !!!!!");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }
}
