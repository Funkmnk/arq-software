package command;

public class RealizarPedidoCommand implements Comando {
    private Pedido pedido;
    
    public RealizarPedidoCommand(Pedido pedido) {
        this.pedido = pedido;
    }

    @Override
    public void executar() {
        pedido.processar();
    }
    
}
