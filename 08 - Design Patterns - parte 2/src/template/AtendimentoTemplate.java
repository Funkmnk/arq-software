package template;

public abstract class AtendimentoTemplate {
    
    public final void atenderChamado(){
        abrirChamado();
        diagnosticar();
        resolver();
        fecharChamado();
    }

    protected void abrirChamado(){
        System.out.println("Chamado Aberto");
    }

    protected abstract void diagnosticar();
    protected abstract void resolver();

    protected void fecharChamado(){
        System.out.println("Chamado Finalizado");
    }
}
