package estruturais.decorator;

public class Cafe implements Bebida{

    @Override
    public String getDescricao() {
        return "Café";
    }

    @Override
    public float getPreco() {
        return 3.0f;
    }
    
}
