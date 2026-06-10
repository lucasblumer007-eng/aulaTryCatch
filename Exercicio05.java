package tratamentoExcecao;

import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner ler = new Scanner(System.in);
        int qtdeAcerto, totalAlunos = 0, somaAcerto = 0;
        String resp;
        String continua ="S";

        try {
            while ((continua.equals("s")) || continua.equals("S")) {
                System.out.println(" #### Informe o gabarito #### ");
                qtdeAcerto = 0;

                System.out.println("Informe a questão 1: ");
                resp = ler.next();
                if (resp.equals("A")) {
                    qtdeAcerto++;
                }
                System.out.println("Informe a questão 2: ");
                resp = ler.next();
                if (resp.equals("B")) {
                    qtdeAcerto++;
                }
                System.out.println("Informe a questão 3: ");
                resp = ler.next();
                if (resp.equals("C")) {
                    qtdeAcerto++;
                }
                somaAcerto = somaAcerto + qtdeAcerto;
                totalAlunos += 1;
                System.out.println("Deseja continuar? S ou N ");
                continua = ler.next();
            }
            System.out.println(" Total de acertos: " + somaAcerto);
            System.out.println("O total de alunos é: " + totalAlunos);
        }catch (RuntimeException e) {
            System.out.println("Utilize apenas letras no gabarito");
        }
        ler.close();
            }
        }
