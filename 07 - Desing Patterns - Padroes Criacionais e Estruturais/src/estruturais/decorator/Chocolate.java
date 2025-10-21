package estruturais.decorator;

public class Chocolate extends AdicionalDecorator {

    public Chocolate(Bebida bebida) {
        super(bebida);
    }

    public String getDescricao(){
        return bebida.getDescricao() + " com Chocolate";
    }

    public float getPreco(){
        return bebida.getPreco() + 2.5f;
    }
    
}
