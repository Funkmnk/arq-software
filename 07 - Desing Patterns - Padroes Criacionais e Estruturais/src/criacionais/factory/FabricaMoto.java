package criacionais.factory;

public class FabricaMoto implements IFabricaVeiculo{

    @Override
    public IVeiculo criar() {
        // Toda a lógica de criação de moto
        return new Moto();
    }
    
}
