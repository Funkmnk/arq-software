package iterator;

import java.util.ArrayList;
import java.util.List;

import state.Chamado;

public class ListaChamado {
    private List<Chamado> chamados = new ArrayList<>();

    public void adicionar(Chamado c){
        chamados.add(c);
    }

    public ChamadoIterador criarIterador(){
        return new ChamadoIterador(chamados);
    }
}
