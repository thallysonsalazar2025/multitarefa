package org.example;

//Colecoes para concorrencia

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class ColecoesParaConcorrencia {
    //todo CopyOnWriteArrayList

    // Ao usar a classe CopyOnWriteArrayList cria se uma coleção com thread safe segura
    // Ou seja toda modificaçao na lista ele vai fazer uma cópia do arei inteiro gerando problema de performance
    // Quando houver operações de escrita não é indicado
    // Usa apenas para processos de leitura.



    //  private static List<String> lista = new CopyOnWriteArrayList<>();
    //  private static Map<Integer, String> mapa = new ConcurrentHashMap<>();

    //todo LinkedBlockingQueue
    //No caso a LinkedBlockingQueue possibilita uma sincronização  sendo uma thread safe onde temos varias thread e varias listas
    // essa classe possibilita
    private static BlockingQueue<String> fila = new LinkedBlockingQueue<>();

    public static void main(String[] args) throws InterruptedException {
        // Coleções que são Thread-safe

        MeuRunnable runnable = new MeuRunnable();
        //todo criando minhas thread's
        Thread t0 = new Thread(runnable);
        Thread t1 = new Thread(runnable);
        Thread t2 = new Thread(runnable);

        //todo inicializando minha thread
        t0.start();
        t1.start();
        t2.start();
        Thread.sleep(500);
//    System.out.println(lista);
//    System.out.println(mapa);
        System.out.println(fila);
    }

    public static class MeuRunnable implements Runnable {
        @Override
        public void run() {
//      lista.add("Inscreva-se no canal!");
//      mapa.put(new Random().nextInt(), "Curta esse vídeo!");
            //todo nesse momento estou adicionando a fila essa frase ou seja no final da fila fifo
            fila.add("Se tiver condições, torne-se um apoiador do canal!");
            // todo para pegar um elemento da fila eu utilizo o método poll respeitando
            //  o fifo ou seja o primeiro a entrar primeiro a sair
//            fila.poll();
            String name = Thread.currentThread().getName();
            System.out.println(name + " inseriu na lista!");
        }
    }
}
