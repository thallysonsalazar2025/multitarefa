package org.example;


import java.util.concurrent.*;

// todo funciona como o ponto de sincronia entre varias Thread's
public class CicleBarrier_1 {
    //todo defini que meu cyclic barrier devera aguardar o processamento de 3 threads
    private static final CyclicBarrier cyclicBarrier = new CyclicBarrier(1);
    private static BlockingQueue<Double> resultadoLista = new LinkedBlockingQueue<>();


    public static void main(String[] args) {
        //todo defini minha thread com o tamanho fixo de 3 thread
        ExecutorService executors = Executors.newFixedThreadPool(1);


        Runnable finalizacaoSoma = ()->{
            double resultadoFinal = 0;

            resultadoFinal += resultadoLista.poll();
            resultadoFinal += resultadoLista.poll();
            resultadoFinal += resultadoLista.poll();
            System.out.println("Resultado final: "+ resultadoFinal);
        };

        //todo criei uma tarefa do tipo Runnable
        Runnable r1Runnable = () -> {
            double calc = calc(55d, 5d);
            System.out.println("Calculo: "+ calc);

            //todo chamada para o metodo await
            awaiting(cyclicBarrier);

            System.out.println("Finaliza o primeiro processamento");
        };

        Runnable r2Runnable = () -> {

            double calc = calc(39d, 1d);
            System.out.println("Calculo: "+ calc);

            awaiting(cyclicBarrier);
            System.out.println("Finaliza o segundo processamento ");
        };

        Runnable r3Runnable = () -> {
            double calc = calc(45d, 5d);
            System.out.println("Calculo: "+ calc);

            awaiting(cyclicBarrier);
            System.out.println("Finaliza o ultimo processamento");
        };


        executors.submit(r1Runnable);
        executors.submit(r2Runnable);
        executors.submit(r3Runnable);


    }

    private static double calc(double valiu, double valiu2) {
        return valiu + valiu2;
    }

    private static void awaiting(CyclicBarrier barrier) {
        try {
            isawait(barrier);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }


    private static void isawait(CyclicBarrier cyclicBarrier) throws InterruptedException, BrokenBarrierException {
        // todo método responsável por criar a barreira do CyclicBarrier ou seja, quando uma tarefa chama esse método
        //  quando definido que ela devera aguardar a execução das 3 threads como feito no escopo da classe
        //  CyclicBarrier ele represa  todos os processos das tarefas:
        try {
            cyclicBarrier.await();
        } catch (InterruptedException | BrokenBarrierException e) {
            throw new RuntimeException(e);
        }
    }


}
