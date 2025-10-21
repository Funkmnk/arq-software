import facade.LojaFacade;
import strategy.PagamentoCartao;
import strategy.PagamentoPix;
import strategy.PagamentoStrategy;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        LojaFacade loja = new LojaFacade();

        PagamentoStrategy pagCartao = new PagamentoCartao();
        PagamentoStrategy pagPix = new PagamentoPix();

        loja.comprar("Pedro", 200, pagPix);
        System.out.println("____________________");
        loja.comprar("José", 15000, pagCartao);
    }
}
