public class TestarCalculadora {
    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println(testarSoma(calc));
        System.out.println(testarSubtracao(calc));
        System.out.println(testarMultiplicacao(calc));
        System.out.println(testarDivisao(calc));
        System.out.println(testarDivisaoPorZero(calc));
        System.out.println(testarComNaN(calc));
        System.out.println(testarComInfinito(calc));
        
    }

    public static String testarSoma(Calculadora calc){
        double resultado = calc.somar(10, 5);
        return resultado == 15 ? "Teste de soma passou" : "Teste de soma falhou";
    }
    public static String testarSubtracao(Calculadora calc){
        double resultado = calc.subtrair(10, 5);
        return resultado == 5 ? "Teste de Subtração passou" : "Teste de Subtração falhou";
    }
    public static String testarMultiplicacao(Calculadora calc){
        double resultado = calc.multiplicar(10, 5);
        return resultado == 50 ? "Teste de Multiplicação passou" : "Teste de Multiplicação falhou";
    }
    public static String testarDivisao(Calculadora calc){
        double resultado = calc.dividir(10, 5);
        return resultado == 2 ? "Teste de Divisão passou" : "Teste de Divisão falhou";
    }

    public static String testarDivisaoPorZero(Calculadora calc){
        try {
            calc.dividir(10, 0);
            return "Teste de divisão por zero falhou";
        } catch (IllegalArgumentException e) {
            return "Teste de divisão por zero Passou";
        }
    }
    public static String testarComInfinito(Calculadora calc){
        try {
            calc.somar(10, Double.POSITIVE_INFINITY);
            return "Teste Com Infinito falhou";
        } catch (IllegalArgumentException e) {
            return "Teste Com Infinito Passou";
        }
    }
    public static String testarComNaN(Calculadora calc){
        try {
            calc.somar(Double.NaN, 5);
            return "Teste com NaN falhou";
        } catch (IllegalArgumentException e) {
            return "Teste com NaN Passou";
        }
    }
}
