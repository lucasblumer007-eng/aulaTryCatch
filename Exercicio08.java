package tratamentoExcecao;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int[] a = new int[2];
        int[] b = new int[2];
        int[] c = new int[4];

        try {
            for (int i = 0; i < 2; i++) {
                System.out.println("Informe o " + i + "° valor..: ");
                a[i] = ler.nextInt();
            }
            for (int i = 0; i < 2; i++) {
                System.out.println("Informe o " + i + "° valor..: ");
                b[i] = ler.nextInt();
            }
            for (int i = 0; i < 4; i++) {
                System.out.println("Informe o " + i + "° valor..: ");
                c[i] = ler.nextInt();
            }
        } catch (InputMismatchException e) {
            System.out.println("Não pode ser letras, vírgulas ou pontos, apenas números inteiros");
        }
    }
}
