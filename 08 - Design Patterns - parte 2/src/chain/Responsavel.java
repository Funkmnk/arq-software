package chain;

public abstract class Responsavel {
    protected Responsavel proximo;    

    public void setResponsavel(Responsavel proximo){
        this.proximo = proximo;
    }

    public abstract void tratar(String tipo);
}
