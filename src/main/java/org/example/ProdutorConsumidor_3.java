package org.example;

import java.util.Random;
import java.util.concurrent.*;

//todo aplicando conceitos de utilizando métódos da infeterface BlockingQueue
public class ProdutorConsumidor_3 {
    //todo criando uma fila com um tamanho definido
    private static final BlockingQueue<Integer> FILA =
            new LinkedBlockingDeque<>(5);

    public static void main(String[] args) {
        //todo criando uma thread produtora
        Runnable produtor = () -> {
//      simulaProcessamento();
            simulaProcessamentoLento();
            System.out.println("Produzindo");
            int numero = new Random().nextInt(10000);
            try {
                //todo faz o input utilizando o método put, que sempre
                // vai verificar se existe espaço para poder produzir
                // se não tiver ele ficará esperando
                FILA.put(numero);

                System.out.println(numero);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
            }
        };

        Runnable consumidor = () -> {
            simulaProcessamento();
//      simulaProcessamentoLento();
            System.out.println("Consumindo");
            try {
                //todo consome o conteudo da fila e utilizando o método take que sempre vai checar se
                // existe algo na fila caso não existe ele ficará esperando um elemento
                Integer take = FILA.take();
                System.out.println(take);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                e.printStackTrace();
            }
        };

        Janelas.monitore(() -> String.valueOf(FILA.size()));

        //todo criado um pool de executores e agendado com delay fixo de 10 milseg
        ScheduledExecutorService executor =
                Executors.newScheduledThreadPool(2);
        executor.scheduleWithFixedDelay(produtor, 0, 10, TimeUnit.MILLISECONDS);
        executor.scheduleWithFixedDelay(consumidor, 0, 10, TimeUnit.MILLISECONDS);
    }

    private static final void simulaProcessamento() {
        int tempo = new Random().nextInt(40);
        try {
            Thread.sleep(tempo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }

    private static final void simulaProcessamentoLento() {
        int tempo = new Random().nextInt(50);
        try {
            Thread.sleep(tempo);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }

}