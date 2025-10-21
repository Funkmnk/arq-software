import chain.Especialista;
import chain.Responsavel;
import chain.ResponsavelN1;
import chain.ResponsavelN2;
import iterator.ChamadoIterador;
import iterator.ListaChamado;
import state.Chamado;
import template.AtendimentoHardware;
import template.AtendimentoTemplate;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        // State
        Chamado chamado = new Chamado();
        chamado.avancar();
        chamado.avancar();
        chamado.avancar();
        System.out.println("Estado Final " + chamado.getEstadoAtual());

        System.out.println("____________");
        //Template
        AtendimentoTemplate atendimento = new AtendimentoHardware();
        atendimento.atenderChamado();
        System.out.println("____________");

        //Chain of responsability
        Responsavel n1 =  new ResponsavelN1();
        Responsavel n2 =  new ResponsavelN2();
        Responsavel especialista = new Especialista();

        n1.setResponsavel(n2);
        n2.setResponsavel(especialista);

        n1.tratar("Simples");
        n1.tratar("Intermediario");
        n1.tratar("Especialista");

        System.out.println("____________");

        // Iterador
        ListaChamado lista = new ListaChamado();
        lista.adicionar(new Chamado());
        lista.adicionar(new Chamado());

        
        ChamadoIterador iterador = lista.criarIterador();
        while (iterador.temProximo()) {
            Chamado c = iterador.proximo();
            System.out.println("Chamado em estado " + c.getEstadoAtual());
        }
    }
}
