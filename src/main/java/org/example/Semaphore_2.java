package org.example;

import java.util.Random;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
//todo Classe Semaphore ela ajuda a fazer controle da concorrencia e do paralelismo
// ou seja quando há uma quantidade de thread's a ser executada ela gerencia e faz
// com que todas as thread's sejam executadas quando houver espaço no exemplo a baixo
// criamos um semaphore com 100 vagas porém temos um limite de 501 thead a ser executadas
// esse controle e gestão que faz e limita o número de threads que rodam simultaneamente,
// ajudanda a controlar a concorrência.

public class Semaphore_2 {
    //todo crio o semaphore e atribuo o limite permitido
    private static final Semaphore SEMAFORO = new Semaphore(100);
    //todo criei um campo integer atomico para garantir sua atomicidade no fluxo
    private static final AtomicInteger QTD = new AtomicInteger(0);

    public static void main(String[] args) {
        //todo criei um pool de thead de agendamento com tamanho definido
        ScheduledExecutorService executor =
                Executors.newScheduledThreadPool(501);
        //todo criei uma tarefa
        Runnable r1 = () -> {
            String name = Thread.currentThread().getName();
            int usuario = new Random().nextInt(10000);

            boolean conseguiu = false;
            QTD.incrementAndGet();
            while (!conseguiu) {
                conseguiu = tryAcquire();
            }
            //todo incremento valor ao campo atomico
            QTD.decrementAndGet();

            System.out.println("Usuário " + usuario
                    + " se inscreveu no canal usando a thread " + name + "\n");

            //todo coloquei a thread para aguardar durante o tempo determinado
            sleep();
            //todo disponibilizo novas vagas para outras thread's que estão aguardando
            SEMAFORO.release();
        };

        Janelas.Mensagem janela = Janelas.criaJanela("QTD");
        Runnable r2 = () -> {
            int qtd = QTD.get();
            janela.setText(qtd + " usuários esperando para increver-se no canal!");
        };

        for (int i = 0; i < 500; i++) {
            executor.execute(r1);
        }
        executor.scheduleWithFixedDelay(r2, 0, 100, TimeUnit.MILLISECONDS);
    }

    private static void sleep() {
        // espera de 1 a 6 segundos
        try {
            int tempoEspera = new Random().nextInt(6);
            tempoEspera++;
            Thread.sleep(1000 * tempoEspera);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
        }
    }

    private static boolean tryAcquire() {
        try {
            return SEMAFORO.tryAcquire(1, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            e.printStackTrace();
            return false;
        }
    }
}
