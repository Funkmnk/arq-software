package chain;

public class ResponsavelN1 extends Responsavel{

    @Override
    public void tratar(String tipo) {
        if (tipo.equals("Simples")) {
            System.out.println("Suporte N1 resolveu o problema");            
        }else{
            proximo.tratar(tipo);
        }
    }
    
}
