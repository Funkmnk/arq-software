package iterator;

import java.util.List;

import state.Chamado;

public class ChamadoIterador {
    private List<Chamado> chamados;
    private int index = 0;

    public ChamadoIterador(List<Chamado> chamados) {
        this.chamados = chamados;
    }

    public boolean temProximo(){
        return index < chamados.size();
    }
    
    public Chamado proximo(){
        return chamados.get(index++);
    }
}
