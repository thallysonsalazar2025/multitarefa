package org.example;


import java.time.LocalTime;
import java.util.concurrent.*;

// todo tarefa de agendamento
public class Executors_Scheduled {
    public static void main(String[] args) {
        //todo Interface: ScheduledExecutorService  capaz de criar uma thread's com numero determinado
        ScheduledExecutorService scheduleService = Executors.newScheduledThreadPool(2);

        // todo O método "schedule" executa uma única vez após um delay
        scheduleService.schedule(new Tarefa(), 1, TimeUnit.SECONDS);


        //todo "FixedRate", a execução acontece em intervalos fixos desde o início da tarefa, sem considerar quanto tempo a execução demorou.
//        scheduledExecutorService.scheduleAtFixedRate(new Tarefa(), 0, 1, TimeUnit.SECONDS);


        //todo . No "FixedDelay", a próxima execução só começa após a execução anterior terminar, somando o tempo extra.
        scheduleService.scheduleWithFixedDelay(new Tarefa(),10,1,TimeUnit.SECONDS);

        //todo interrompe a execução do agendamento
//        scheduledExecutorService.shutdown();

    }

    public static class Tarefa implements Runnable {
        @Override
        public void run() {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            String name = Thread.currentThread().getName();
            System.out.println(name + ": Thread executada agendamento:  "+ LocalTime.now());

            String name1 = Thread.currentThread().getName();
            System.out.println(name1 + ": Inscreva-se no canal!");
        }
    }
}
