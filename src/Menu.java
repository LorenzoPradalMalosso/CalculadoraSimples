import java.util.Scanner;

public class Menu {

    // atributos
    double num1, num2, resultado, numUnico;
    String operacao;
    boolean continuar = true;
    boolean possivel;

    Scanner sc = new Scanner(System.in); // permite entrada de dados

    // métodos

    public void calculadora() {
        // para usar a calculadora - biblioteca de Scanner
        // usar um laço de repetição
        // do - while
        do {
            System.out.println("===Calculadora Simples===");
            System.out.println("===Escolha a Operação===");
            System.out.println("1. Soma");
            System.out.println("2. Subtração");
            System.out.println("3. Multiplicação");
            System.out.println("4. Divisão");
            System.out.println("5. Resto");
            System.out.println("6. Soma com mais de 2 números");
            System.out.println("7. Raiz Quadrada");
            System.out.println("8. Potência");
            System.out.println("9. Sair");
            System.out.println("===========================");
            System.out.println("Escolha: ");
            // le o que o usuário digitou
            operacao = sc.next();
            // Escolhi a Operação -> Decisão

            Calculos cl = new Calculos();

            switch (operacao) {
                case "1":
                    informeNumero();
                    resultado = cl.soma(num1, num2);
                    exibirResultado();
                    break;
                case "2":
                    informeNumero();
                    resultado = cl.subtracao(num1, num2);
                    exibirResultado();
                    break;
                case "3":
                    informeNumero();
                    resultado = cl.multiplicacao(num1, num2);
                    exibirResultado();
                    break;
                case "4":
                    possivel = true;
                    do {
                        informeNumero();
                        if (num2 == 0) {
                            System.out.println("Não é possível dividir por zero. Digite novamente!");
                        }
                    } while (possivel && num2 == 0);
                    resultado = cl.divisao(num1, num2);
                    exibirResultado();
                    break;
                case "5":
                    informeNumero();
                    resultado = cl.resto(num1, num2);
                    exibirResultado();
                    break;
                case "6":
                    System.out.println("Informe a quantidade de números que você quer somar:");
                    numUnico = sc.nextDouble();
                    resultado = cl.soma3(numUnico);
                    exibirResultado();
                    break;
                case "7":
                    System.out.println("Informe o número:");
                    numUnico = sc.nextDouble();
                    resultado = cl.raiz(numUnico);
                    exibirResultado();
                    break;
                case "8":
                    informeNumero();
                    resultado = cl.potencia(num1, num2);
                    exibirResultado();
                    break;
                case "9":
                    System.out.println("Obrigado por utilizar meu sitema. Até mais!");
                    continuar = false;
                    break;
                default:
                    System.out.println("Digite uma opção válida!");
                    break;
            }
        } while (continuar);
    }

    public void informeNumero() {
        System.out.println("Informe o N° 1: ");
        num1 = sc.nextDouble();// le ovalor e converte em double
        System.out.println("Informe o N° 2: ");
        num2 = sc.nextDouble();
    }

    public void exibirResultado() {
        System.out.println("O Resultado é " + resultado + "\n\n");
    }
}