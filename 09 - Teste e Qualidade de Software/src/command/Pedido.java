package command;

public class Pedido {
    private double valor;

    public Pedido(double valor) {
        this.valor = valor;
    }
    
    public void processar(){
        System.out.println("Pedido de R$ " + valor + "Processado.");
    }
}
