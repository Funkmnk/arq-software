package criacionais.builder;

public class Casa {
    private String tipo;
    private int quartos;
    private boolean temGaragem;

    private Casa(Builder builder) {
        this.tipo = builder.tipo;
        this.quartos = builder.quartos;
        this.temGaragem = builder.temGaragem;
    }

    @Override
    public String toString() {
        return "Casa [tipo=" + tipo + ", quartos=" + quartos + ", temGaragem=" + (temGaragem? "Sim": "Não") + "]";
    }

    public static class Builder{
        private String tipo;
        private int quartos;
        private boolean temGaragem;

        public Builder(String tipo){
            this.tipo = tipo;
            this.quartos = 1;
        }

        public Builder quartos(int quartos){
            this.quartos = quartos;
            return this;
        }

        public Builder comGaragem(){
            this.temGaragem = true;
            return this;
        }

        public Casa construir(){
            return new Casa(this);
        }

    }
    
}
