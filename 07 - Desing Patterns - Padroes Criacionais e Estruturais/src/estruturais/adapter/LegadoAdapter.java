package estruturais.adapter;

public class LegadoAdapter implements Reprodutor{
    private SistemaLegado legado;

    public LegadoAdapter(SistemaLegado legado){
        this.legado = legado;
    }
    @Override
    public void reproduzir(String arquivo) {
        legado.iniciar("XYZ: " + arquivo);
        
    }
    
}
