package tratamentoExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double v1 = 0, v2 = 0, v3 = 0;

        try {
            System.out.println("Informe o valor 1: ");
            v1 = ler.nextDouble();
            System.out.println("Informe o valor 2: ");
            v2 = ler.nextDouble();
            System.out.println("Informe o valor 3: ");
            v3 = ler.nextDouble();

            if (v1 == v2 && v1 == v3)
                System.out.println("Todos são iguais");
            else if (v1 > v2 && v1 > v3)
                System.out.println("O 1° Valor é o maior " + v1);
            else if (v2 > v3)
                System.out.println("O 2° Valor é o maior " + v2);
            else
                System.out.println("O 3° Valor é o maior");
        } catch (InputMismatchException e) {
            System.out.println("Não coloque ponto nem letras, somente números com vírgula");
        }
        ler.close();

    }
}

