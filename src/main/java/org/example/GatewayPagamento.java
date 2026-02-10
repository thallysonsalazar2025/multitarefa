package org.example;

import java.math.BigDecimal;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;

public class GatewayPagamento {

    // AtomicBoolean: Controla se o sistema está ativo de forma thread-safe.
    // Evita que uma thread leia "true" enquanto outra está mudando para "false".
    private final AtomicBoolean sistemaAtivo = new AtomicBoolean(true);

    // AtomicLong: Contador de transações.
    // Garante que cada transação receba um ID único e sequencial, mesmo com milhares de requisições por segundo.
    private final AtomicLong contadorTransacoes = new AtomicLong(0);

    // AtomicReference: Guarda o valor total processado.
    // Usado aqui para atualizar uma referência de objeto (BigDecimal) de forma atômica.
    private final AtomicReference<BigDecimal> valorTotalProcessado = new AtomicReference<>(BigDecimal.ZERO);

    public void processarPagamento(BigDecimal valor) {
        // Verifica se o sistema está ativo
        if (!sistemaAtivo.get()) {
            throw new IllegalStateException("Sistema em manutenção. Tente novamente mais tarde.");
        }

        // Gera ID da transação (incremento atômico)
        long idTransacao = contadorTransacoes.incrementAndGet();

        // Atualiza o valor total de forma atômica
        // O accumulateAndGet garante que a soma seja feita corretamente mesmo se
        // múltiplos pagamentos ocorrerem ao mesmo tempo.
        valorTotalProcessado.accumulateAndGet(valor, BigDecimal::add);

        System.out.println("Transação #" + idTransacao + " processada. Valor: " + valor);
    }

    public void entrarEmManutencao() {
        // Define o sistema como inativo atomicamente
        sistemaAtivo.set(false);
        System.out.println("Sistema entrou em modo de manutenção.");
    }

    public BigDecimal getTotalProcessado() {
        return valorTotalProcessado.get();
    }
}