package tratamentoExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        double x = 0;
try {
        System.out.println("Digite uma nota: ");
        x = ler.nextDouble();

            if (x >= 6)
                System.out.println("Você está aprovado");

            else if (x < 6 && x >= 4)
                System.out.println("Exame");
            else
                System.out.println("Reprovado");
        } catch (InputMismatchException e) {
            System.out.println("Não utilize ponto nem letras, apenas números que tenham vírgula ou não");
        }
        ler.close();
    }
}
