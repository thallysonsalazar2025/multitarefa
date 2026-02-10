package org.example;

import java.util.Optional;
import java.util.Random;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

//todo Critical Section - Seção/Regiao Critica:
// sempre será o campo ou processo onde existe a concorrencia ou onde o recurso esta sendo compartilhado
// no caso do código a baixo os campos: (LISTA, produzindo, consumindo),
// compartilhados pelas thread produtor e consumidor
public class ProdutorConsumidor_2 {

    //todo Exclusão mutua:
    // È a solução para o problema de critical Section onde fazemos com que 1 thread
    // não consiga realizar operações até que a outra finalize assim como exemplos
    // anteriores que utilizei locker para algumas thread's com concorrencia
    private static final BlockingQueue<Integer> LISTA = new LinkedBlockingDeque<>(5);
    private static boolean produzindo = true;
    private static boolean consumindo = true;
    private static final Lock LOCK = new ReentrantLock();

    public static void main(String[] args) {

        Thread produtor = new Thread(() -> {
            while (true) {
                try {
                    simulaProcessamento();

                    //todo para resolver a regiao critica implementanmos o Lock entre as
                    // tarefas fazendo o processo de isolamento de threads e fazendo a exclusao mutua.
                    LOCK.lock();

                    if (produzindo) {
                        System.out.println("Produzindo");
                        int numero = new Random().nextInt(10000);
                        LISTA.add(numero);
                        if (LISTA.size() == 5) {
                            System.out.println("Pausando produtor.");
                            produzindo = false;
                        }
                        if (LISTA.size() == 1) {
                            System.out.println("Iniciando consumidor.");
                            consumindo = true;
                        }

                    } else {
                        System.out.println("!!! Produtor dormindo!");
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
                LOCK.unlock();
            }
        });

        Thread consumidor = new Thread(() -> {
            while (true) {
                try {
                    simulaProcessamento();
                    LOCK.lock();
                    if (consumindo) {
                        System.out.println("Consumindo");
                        Optional<Integer> numero = LISTA.stream().findFirst();
                        numero.ifPresent(n -> {
                            LISTA.remove(n);
                        });
                        if (LISTA.size() == 0) {
                            System.out.println("Pausando consumidor.");
                            consumindo = false;
                        }
                        if (LISTA.size() == 4) {
                            System.out.println("Iniciando produtor.");
                            produzindo = true;
                        }
                    } else {
                        System.out.println("??? Consumidor dormindo!");
                    }
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
                LOCK.lock();
            }

        });

        Janelas.monitore(() -> String.valueOf(LISTA.size()));

        produtor.start();
        consumidor.start();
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
}
