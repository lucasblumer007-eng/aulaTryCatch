package tratamentoExcecao;

import java.util.Scanner;

public class Exemplo01 {
    public static void main(String[] args) {
        int a, b, c;
        Scanner ler = new Scanner(System.in);
        a = 10;
        try {
            System.out.println("Digite um número: ");
            b = ler.nextInt();
            c = a / b;
            System.out.println("Valor de C: " + c);
        } catch (ArithmeticException e) {
            System.out.println("Não é possível dividir por 0");

            ler.close();
        }
    }
}

