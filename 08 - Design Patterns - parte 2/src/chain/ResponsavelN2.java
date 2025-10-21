package chain;

public class ResponsavelN2 extends Responsavel{

    @Override
    public void tratar(String tipo) {
        if (tipo.equals("Intermediario")) {
            System.out.println("Suporte N2 resolveu o problema");
        }else{
            proximo.tratar(tipo);
        }
    }
    
}
