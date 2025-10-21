package chain;

public class Especialista extends Responsavel{

    @Override
    public void tratar(String tipo) {
        System.out.println("Especialista resolveu o problema " + tipo);
    }
    
}
