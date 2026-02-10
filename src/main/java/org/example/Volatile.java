package org.example;

// todo classe Volatile  e Yield

// todo java concurrency livro



public class Volatile {
    //todo Yield - Ela da para o gerenciamento do S.O que no momento a thread
    // não esta apta a ser de fato executada
    // embora seu status ja esteja running e nisso a thread atravez do método Yield
    //  ela acaba passando ao S.O que utilize o processamento para outra thread


    //todo volatile ele basicamente diz que a variavel deve sempre considerar o valor atribuida na memoria local
    // e não considerar o valor atribuida ao campo na memoria cache evitando que em determinado momento
    // exista incompatibilidade de valor atribuido a um campo no caso o campo sempre estara com valor real atribuido a ele

    //todo desvantagem: ao deixar de utilizar o cache local e utilizar o valor atribuido direto na memoria ran e abrir mão
    // e não usar o cache você acaba perdendo em performance, mas o programa acaba ficando mais paralelizavel e com isso
    // ganha se muita performance

    private static int numero = 0;
    private static boolean preparado = false;

    private static class MeuRunnable implements Runnable {
        @Override
        public void run() {
            while (!preparado) {
                Thread.yield();
            }

            System.out.println(numero);
        }
    }

    public static void main(String[] args) {
        Thread t0 = new Thread(new MeuRunnable());
        t0.start();
        numero = 42;
        preparado = true;
    }
}