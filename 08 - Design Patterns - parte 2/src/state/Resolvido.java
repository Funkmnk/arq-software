package state;

public class Resolvido implements EstadoChamado {

    @Override
    public void avancar(Chamado chamado) {
        System.out.println("Chamado Resolvido");
    }
    
}
