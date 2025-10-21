package criacionais;

public class Singleton {
    private static Singleton instancia;

    private Singleton(){
        System.out.println("Singleton: Instância Criada");
    }

    public static Singleton getInstancia(){
        if (instancia == null) {
        }
        instancia = new Singleton();
        return instancia;
    }

    public void executar(){
        System.out.println("Singleton: Executando");
    }
    
}
