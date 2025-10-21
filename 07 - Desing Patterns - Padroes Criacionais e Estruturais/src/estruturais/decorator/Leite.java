package estruturais.decorator;

public class Leite extends AdicionalDecorator {

    public Leite(Bebida bebida) {
        super(bebida);
    }

    public String getDescricao(){
        return bebida.getDescricao() + " com Leite";
    }

    public float getPreco(){
        return bebida.getPreco() + 1.5f;
    }
    
}
