package org.example;
//todo Executor com uma unica thread

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class Executors_SingleThread_Callabl {

    static void main(String[] args) throws InterruptedException {
        //todo ExecutorService
        // tem varios métodos que tem varios executores que possibilita criar uma thread
        // de execução unica atravez do método  newSingleThreadExecutor
        ExecutorService executor = null;
        try {
            executor = Executors.newSingleThreadExecutor();
            //todo método: execute
            // é o método responsável por executar a thread recebendo um objeto do tipo Runnable
            executor.execute(new Tarefa());
            executor.execute(new Tarefa());
            executor.execute(new Tarefa());
            //todo Future:
            // A interface Future é responsável por obter um retorno de um executer
            // possibilita utilizar o método isDone para verificar se a thread ja foi finalizada
            Future<?> future = executor.submit(new Tarefa());

            System.out.println(future.isDone());
            executor.shutdown();
            executor.awaitTermination(10, TimeUnit.SECONDS);
            System.out.println(future.isDone());
        } catch (Exception e) {
            throw e;
        } finally {
            if (executor != null) {
//        executor.shutdown();
                executor.shutdownNow();
            }
        }
    }

    public static class Tarefa implements Runnable {
        @Override
        public void run() {
            String name = Thread.currentThread().getName();
            System.out.println(name + ": Inscreva-se no canal!");
        }
    }
}
