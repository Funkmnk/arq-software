package estruturais.composite;

public class ArquivoImagem implements Arquivo {
    private String nome;

    public ArquivoImagem(String nome){
        this.nome = nome;
    }

    @Override
    public void exibir() {
       System.out.println("Imagem: " + nome);
        
    }

    @Override
    public String toString() {
        return "ArquivoImagem [nome=" + nome + "]";
    }
    
}
