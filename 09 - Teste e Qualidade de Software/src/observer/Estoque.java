package observer;

public class Estoque implements Observador {

    @Override
    public void atualizar(String mensagem) {
        System.out.println("Estoque recebeu notificação: " + mensagem);
    }   
}
