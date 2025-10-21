import java.util.ArrayList;

import criacionais.Singleton;
import criacionais.builder.Casa;
import criacionais.factory.FabricaCarro;
import criacionais.factory.FabricaMoto;
import criacionais.factory.IFabricaVeiculo;
import criacionais.factory.IVeiculo;
import estruturais.adapter.LegadoAdapter;
import estruturais.adapter.Reprodutor;
import estruturais.adapter.SistemaLegado;
import estruturais.composite.ArquivoImagem;
import estruturais.composite.ArquivoTexto;
import estruturais.composite.Pasta;
import estruturais.decorator.Bebida;
import estruturais.decorator.Cafe;
import estruturais.decorator.Chocolate;
import estruturais.decorator.Leite;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Desing Patterns");

        testarPatternsCriacionais();
        testarPatternsEstruturais();
    }

    public static void testarPatternsCriacionais(){

        System.out.println("=== Singleton ===");

        Singleton s1 = Singleton.getInstancia();
        s1.executar();

        Singleton s2 = Singleton.getInstancia();
        s2.executar();

        System.out.println((s1 == s2)? "Os objetos são iguais" : "Objetos Diferentes" );


        System.out.println("=== Factory ===");

        IFabricaVeiculo fabricaCarro = new FabricaCarro();
        IFabricaVeiculo fabricaMoto = new FabricaMoto();

        IVeiculo carro = fabricaCarro.criar();
        IVeiculo moto = fabricaMoto.criar();

        carro.mover();
        moto.mover();

        System.out.println("=== Builder ===");

        Casa casaSimples = new Casa.Builder("Sobrado")
            .quartos(2)
            .construir();

        Casa casaComGaragem = new Casa.Builder("Sobrado")
            .comGaragem()
            .quartos(3)
            .construir();
    
        System.out.println(casaSimples);
        System.out.println(casaComGaragem);
    }

    public static void testarPatternsEstruturais(){

        System.out.println("=== Adapter ===");

        SistemaLegado sistemaLegado = new SistemaLegado();

        Reprodutor reprodutor = new LegadoAdapter(sistemaLegado);

        reprodutor.reproduzir("teste.mp3");

        System.out.println("=== Composite ===");

        Pasta pastaRaiz =  new Pasta("Raiz", new ArrayList<>());
        pastaRaiz.adicionar(new ArquivoImagem("Image.png"));
        pastaRaiz.adicionar(new ArquivoTexto("text.txt"));

        Pasta subPasta = new Pasta("SubPasta", new ArrayList<>());
        subPasta.adicionar(new ArquivoImagem("arquivo.jpg"));

        pastaRaiz.adicionar(subPasta);

        pastaRaiz.exibir();


        System.out.println("=== Decorator ===");

        Bebida pedido1 = new Cafe();
        System.out.println(pedido1.getDescricao() + " - R$ " + pedido1.getPreco());

        Bebida pedido2 = new Leite(pedido1);
        System.out.println(pedido2.getDescricao() + " - R$ " + pedido2.getPreco());
        

        Bebida pedido3 = new Chocolate(pedido2);
        System.out.println(pedido3.getDescricao() + " - R$ " + pedido3.getPreco());

        Bebida pedido4 = new Leite(new Chocolate(new Cafe()));
        System.out.println(pedido4.getDescricao() + " - R$ " + pedido4.getPreco());
    }
}
