package template;

public class AtendimentoHardware extends AtendimentoTemplate {

    @Override
    protected void diagnosticar() {
        System.out.println("Diagnosticando o problema de hardware");
    }

    @Override
    protected void resolver() {
        System.out.println("Troca de peça realizada");
    }
    
}
