package state;

public class EmAndamento implements EstadoChamado {

    @Override
    public void avancar(Chamado chamado) {
        System.out.println("Chamado para de Em Adamento para Resolvido");
        chamado.setEstado(new Resolvido());
    }
    
}
