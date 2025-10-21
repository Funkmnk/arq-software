package observer;

import java.util.ArrayList;
import java.util.List;

public class PedididoSubject {
    private List<Observador> observadores = new ArrayList<>();

    public void adicionarObservador(Observador o){
        observadores.add(o);
    }

    public void notificar(String mensagem){
        for (Observador o : observadores) {
            o.atualizar(mensagem);
        }
    }
}
