package criacionais.factory;

public class FabricaCarro implements IFabricaVeiculo{

    @Override
    public IVeiculo criar() {
        // Toda a lógica de criação da classe carro
        return new Carro();
    }
    
}
