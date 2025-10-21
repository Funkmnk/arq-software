package criacionais.factory;

public class Carro implements IVeiculo {

    @Override
    public void mover() {   
        System.out.println("Carro movendo");
    }
    
}
