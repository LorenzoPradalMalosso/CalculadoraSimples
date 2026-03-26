import java.util.Scanner;

public class Calculos {
    // classe para criar os cálculos
    Scanner sc = new Scanner(System.in);
    // métodos

    // soma
    public double soma(double a, double b) {
        return (a + b);
    }

    // subtração
    public double subtracao(double a, double b) {
        return (a - b);
    }

    // multiplicação
    public double multiplicacao(double a, double b) {
        return (a * b);
    }

    // divisão
    public double divisao(double a, double b) {
        return (a / b);
    }

    // resto
    public double resto(double a, double b) {
        return (a % b);
    }

    // soma +2 números
    public double soma3(double num) {
        double result = 0;
        double numAtual = 0;
        for (int i = 0; i < num; i++) {
            System.out.println("N° " + (i + 1));
            numAtual = sc.nextDouble();
            result = result + numAtual;
        }
        return (result);
    }

    // riz quadrada
    public double raiz(double numUnico) {
        double result = 0;
        result = Math.sqrt(numUnico);
        return (result);
    }

    // potencia
    public double potencia(double a, double b) {
        double result = 0;
        result = Math.pow(a, b);
        return (result);
    }
}