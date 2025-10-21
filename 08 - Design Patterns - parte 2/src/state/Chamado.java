package state;

public class Chamado {
    private EstadoChamado estado;

    public Chamado() {
        this.estado = new Aberto();
    }
    
    public void setEstado(EstadoChamado estado){
        this.estado = estado;
    }

    public void avancar(){
        estado.avancar(this);
    }

    public String getEstadoAtual(){
        return estado.getClass().getSimpleName();
    }
}
