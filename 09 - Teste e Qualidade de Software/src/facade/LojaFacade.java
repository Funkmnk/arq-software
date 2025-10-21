package facade;

import command.Caixa;
import command.Comando;
import command.Pedido;
import command.RealizarPedidoCommand;
import observer.Cliente;
import observer.Estoque;
import observer.PedididoSubject;
import strategy.PagamentoStrategy;

public class LojaFacade {
    public void comprar(String nomeCliente, double valor, PagamentoStrategy pagamento){
        // Strategy
        pagamento.pagar(valor);

        // Observer
        PedididoSubject subject = new PedididoSubject();
        subject.adicionarObservador(new Cliente(nomeCliente));
        subject.adicionarObservador(new Estoque());
        subject.notificar("Pedido de R$ " + valor + " Realizado");

        // Command
        Pedido pedido = new Pedido(valor);
        Comando comando = new RealizarPedidoCommand(pedido);
        Caixa caixa = new Caixa();
        caixa.executarComando(comando);

    }
}
