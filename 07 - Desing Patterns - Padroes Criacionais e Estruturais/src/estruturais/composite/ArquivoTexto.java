package estruturais.composite;

public class ArquivoTexto implements Arquivo{
    private String nome;

    public ArquivoTexto(String nome){
        this.nome = nome;
    }

    @Override
    public void exibir() {
        System.out.println("Texto: " + nome);
        
    }

    @Override
    public String toString() {
        return "ArquivoTexto [nome=" + nome + "]";
    }

    
}
