package strategy;

public class PagamentoCartao implements PagamentoStrategy {

    @Override
    public void pagar(double valor) {
        System.out.println("O Pagamento de R$ " + valor + " foi realizado no cartão");
    }
    
}
