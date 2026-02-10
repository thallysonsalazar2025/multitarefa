# ☕ Estudo de Concorrência e Multithreading em Java

Este projeto é um repositório de conhecimento e exemplos práticos sobre programação concorrente em Java, com o objetivo de consolidar os conceitos aprendidos. O conteúdo foi inspirado e baseado no excelente curso do canal **[@rinaldodev](https://www.youtube.com/watch?v=VBjShHGNixQ)**.

Aqui, você encontrará implementações de várias técnicas e ferramentas que o Java oferece para gerenciar tarefas em múltiplas threads de forma segura e eficiente.

---

## ✨ Conceitos e Exemplos Implementados

### 1. Gerenciamento de Threads com `ExecutorService`
O `ExecutorService` é um framework poderoso para gerenciar um pool de threads, permitindo a execução de tarefas assíncronas de forma controlada.

- **Múltiplas Threads (`newFixedThreadPool`, `newCachedThreadPool`)**: Demonstra como criar pools de threads para executar várias tarefas simultaneamente e obter seus resultados futuros (`Future`).
  - **Exemplo**: [`Executors_MultiThread.java`](./src/main/java/org/example/Executors_MultiThread.java)

- **Single Thread com `Callable`**: Exemplo de como usar um executor de thread única para rodar uma tarefa que retorna um valor.
  - **Exemplo**: [`Executors_SingleThread_Callable.java`](./src/main/java/org/example/Executors_SingleThread_Callable.java)

- **Tarefas Agendadas (`ScheduledExecutorService`)**: Como agendar tarefas para serem executadas após um delay ou em intervalos fixos.
  - **Exemplo**: [`Executors_Scheduled.java`](./src/main/java/org/example/Executors_Scheduled.java)

### 2. Sincronização e Locks
Mecanismos essenciais para proteger seções críticas do código e evitar condições de corrida.

- **`synchronized`**: A forma mais clássica de garantir que apenas uma thread acesse um bloco de código ou método por vez.
  - **Exemplos**: [`Syncronized_1.java`](./src/main/java/org/example/Syncronized_1.java), [`Syncronized_2.java`](./src/main/java/org/example/Syncronized_2.java)

- **`ReentrantLock`**: Uma alternativa mais flexível e poderosa ao `synchronized`, oferecendo mais controle sobre o bloqueio.
  - **Exemplo**: [`ReentrantLock_1.java`](./src/main/java/org/example/ReentrantLock_1.java)

- **`ReentrantReadWriteLock`**: Um lock otimizado para cenários de leitura e escrita, permitindo múltiplas leituras simultâneas, mas apenas uma escrita exclusiva.
  - **Exemplo**: [`ReentrantReadWriteLock_1.java`](./src/main/java/org/example/ReentrantReadWriteLock_1.java)

### 3. Semáforos (`Semaphore`)
Utilizado para controlar o acesso a um recurso compartilhado, limitando o número de threads que podem acessá-lo simultaneamente.

- **Exemplo**: Simula usuários se inscrevendo em um canal com um número limitado de "vagas" simultâneas.
  - **Código**: [`Semaphore_1.java`](./src/main/java/org/example/Semaphore_1.java)

### 4. Padrão Produtor-Consumidor (`BlockingQueue`)
Um padrão de design clássico para concorrência, onde uma ou mais threads (produtores) criam itens e os colocam em uma fila, enquanto outras threads (consumidores) os retiram e processam.

- **Exemplo**: Implementação usando `LinkedBlockingDeque` para coordenar a produção e o consumo de itens de forma segura.
  - **Código**: [`ProdutorConsumidor_3.java`](./src/main/java/org/example/ProdutorConsumidor_3.java)

### 5. Variáveis Atômicas (`java.util.concurrent.atomic`)
Classes que fornecem operações atômicas em tipos primitivos e referências, sendo uma alternativa mais performática aos locks em cenários de contadores ou atualizações simples.

- **Exemplo**: Demonstra o uso de `AtomicInteger`, `AtomicBoolean` e `AtomicReference`.
  - **Código**: [`ClasseAtomica.java`](./src/main/java/org/example/ClasseAtomica.java)

### 6. Outras Ferramentas de Sincronização

- **`CountDownLatch`**: Permite que uma ou mais threads esperem até que um conjunto de operações em outras threads seja concluído.
  - **Exemplo**: [`CountDownLatch_1.java`](./src/main/java/org/example/CountDownLatch_1.java)

- **`CyclicBarrier`**: Permite que um grupo de threads espere umas pelas outras em um ponto de barreira comum antes de continuar a execução.
  - **Exemplo**: [`CicleBarrier_1.java`](./src/main/java/org/example/CicleBarrier_1.java)

- **`Exchanger`**: Permite que duas threads troquem objetos em um ponto de sincronização.
  - **Exemplo**: [`Exchanger_1_.java`](./src/main/java/org/example/Exchanger_1_.java)

### 7. Coleções Concorrentes
O Java oferece coleções thread-safe otimizadas para ambientes concorrentes, que são alternativas mais eficientes do que usar `Collections.synchronizedCollection`.

- **Exemplos**: [`ColecoesParaConcorrencia.java`](./src/main/java/org/example/ColecoesParaConcorrencia.java), [`Syncronized_Colecoes.java`](./src/main/java/org/example/Syncronized_Colecoes.java)

---

Este projeto serve como um guia prático e um "cheatsheet" para revisitar e aplicar conceitos de concorrência em Java. Sinta-se à vontade para explorar, modificar e expandir os exemplos!
