public class Calculadora {
    public double somar(double a, double b){
        validarNumeros(a, b);
        return a + b;
    }
    public double subtrair(double a, double b){
        validarNumeros(a, b);
        return a - b;
    }
    public double multiplicar(double a, double b){
        validarNumeros(a, b);
        return a * b;
    }
    public double dividir(double a, double b){
        validarNumeros(a, b);
        if (b == 0) {
            throw new IllegalArgumentException("Erro: divisão por zero");
        }
        return a / b;
    }

    private void validarNumeros(double a, double b){
        if (Double.isNaN(a) || Double.isNaN(b)) {
            throw new IllegalArgumentException("Erro: entrada inválida - isNaN");
        }
        if (Double.isInfinite(a) || Double.isInfinite(b)) {
            throw new IllegalArgumentException("Erro: entrada inválida - Infinito");
        }
    }   
}
