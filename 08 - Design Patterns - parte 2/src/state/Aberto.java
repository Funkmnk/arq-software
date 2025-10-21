package state;

public class Aberto implements EstadoChamado{

    @Override
    public void avancar(Chamado chamado) {
        System.out.println("Chamado passou de Aerto para Em Andamento");
        chamado.setEstado(new EmAndamento());
    }
    
}
