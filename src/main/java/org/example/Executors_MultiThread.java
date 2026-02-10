package org.example;

import java.util.List;
import java.util.Random;
import java.util.concurrent.*;

//todo Executor de multiplas Thread

public class Executors_MultiThread {
    //todo caso exeda o limite de tempo ele irá executar o InterruptedException
    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService executor = null;
        try {

            //todo  Cria um pool de threads com  uma quantidade fixa de thread no exemplo abaixo 5:
//            executor = Executors.newFixedThreadPool(5);

            //todo  Cria um pool de threads  sem definir uma quantidade fixa de thread
            // no caso ele faz um cache de thread e reuliza as thread's e quando uma thread ficar sem ser utilizada
            // por 60 seg a thread é destruida automaticamente, se não tver uma quantidade pequena de tarefas não é bom o programa
            // ficar criando  thread's sem um limite definido
//            executor = Executors.newCachedThreadPool();
            Tarefa t1 = new Tarefa();
            Tarefa t2 = new Tarefa();
            Tarefa t3 = new Tarefa();
            Tarefa t4 = new Tarefa();


            //todo O método invokeAny retorna a primeira thread encontrada a string da primeira ex de implementação:
            // List<Future<String>> futures = executor.invokeAny(List.of(t1, t2, t3, t4));


            //todo O método invokeAll uma lista de futures com todas as threads ex:
            List<Future<String>> futures = executor.invokeAll(List.of(t1, t2, t3, t4));
            for(int i = 0; i < futures.size(); i++){
                System.out.println(futures.get(i).get());
            }

            //todo obtenho o retorno da da execução da thread que criou um pool de 5 Thread
            //  obetenho o retorno de cada execuçao criando uma nova thread
            Future<String> f1 = executor.submit(new Tarefa());
            System.out.println(f1.get());

            Future<String> f2 = executor.submit(new Tarefa());
            Future<String> f3 = executor.submit(new Tarefa());

            //todo imprime
            System.out.println(f2.get());
            System.out.println(f3.get());
        } catch (Exception e) {
            throw e;
        } finally {
            //todo finaliza a thread
            if (executor != null) {
                executor.shutdown();
            }
        }
    }

    public static class Tarefa implements Callable<String> {

        @Override
        public String call() throws Exception {
            Thread.sleep(1000);
            String name = Thread.currentThread().getName();
            int nextInt = new Random().nextInt(1000);
            return name + ": Inscreva-se no canal! " + nextInt;
        }
    }
    //todo quado eu tenho um pool de thread eu preciso ter varias tarefas e varias execucoes deal

}
