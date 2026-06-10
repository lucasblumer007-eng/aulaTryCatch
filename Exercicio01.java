package tratamentoExcecao;

import java.util.Scanner;

public class Exercicio01 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int a, b;
        System.out.println("Informe o primeiro valor: ");
        a = ler.nextInt();

        System.out.println("Informe o segundo valor: ");
        b = ler.nextInt();

        try {
            System.out.println("Resultado");
            System.out.println("Soma: " + (a + b));
            System.out.println("Subtração: " + (a - b));
            System.out.println("Multiplicação: " + (a * b));
            System.out.println("Divisão inteira: " + (a % b));
            System.out.println("Divisão exata: " + ((double) a / b));
            ler.close();
        } catch (ArithmeticException e) {
            System.out.println("Não pode ser divisível por zero!");
        }
    }
}