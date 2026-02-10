package org.example;


import java.util.Random;
import java.util.concurrent.*;

//todo diferente do run o Callable sempre tem que retornar um valor
public class Executors_SingleThread_Callable {
    public static void main(String[] args) throws Exception {
        ExecutorService executor = null;
        try {
            executor = Executors.newSingleThreadExecutor();

            Future<String> future = executor.submit(new Tarefa());

            System.out.println(future.isDone());
            //todo o ideal é passar um valor de time out  para limitar o tempo de retorno e não fique
            // eternamente consumindo recurso e nunca retorne
            System.out.println(future.get(10, TimeUnit.SECONDS));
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

    //todo a interface Callable possibilita a thread a ter um retorno
    // "Callable<String>" nesse caso esta retornando uma String
    public static class Tarefa implements Callable<String> {

        @Override
        public String call() throws Exception {
            Thread.sleep(1000);
            String name = Thread.currentThread().getName();
            int nextInt = new Random().nextInt(1000);
            return name + ": Inscreva-se no canal! " + nextInt;
        }
    }
}
