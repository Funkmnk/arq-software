package estruturais.composite;

import java.util.List;

public class Pasta implements Arquivo{
    private String nome;
    private List<Arquivo> arquivos;

    public Pasta(String nome, List<Arquivo> arquivos) {
        this.nome = nome;
        this.arquivos = arquivos;
    }

    public void adicionar(Arquivo arquivo){
        arquivos.add(arquivo);
    }

    @Override
    public void exibir() {
        System.out.println("Nome: " + nome);
        arquivos.forEach(System.out::println);
        
    }

    @Override
    public String toString() {
        return "Pasta [nome=" + nome + ", arquivos=" + arquivos + "]";
    }

    
}
