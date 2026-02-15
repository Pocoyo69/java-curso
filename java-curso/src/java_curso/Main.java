package java_curso;

import java.util.Scanner;


public class Main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);

        System.out.println("Bem vindo a tabuada.");

        while (true) {
            System.out.println("");
            System.out.println("1- Ver tabuada até 10.");
            System.out.println("2- Ver tabuada até outro número.");
            System.out.println("3- Sair.");
            System.out.print("Escolha :");
            int opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Escolha o numero na qual voce quer ver a tabuada: ");
                int num = sc.nextInt();

                for (int i = 1; i <= 10; i++) {
                    System.out.println(num + " x " + i + " = " + (num * i));
                }
            } else if (opcao == 2) {
                System.out.println("Escolha o numero na qual voce quer ver a tabuada: ");
                int num = sc.nextInt();

                System.out.println("Até quanto: ");
                int multiplicador = sc.nextInt();

                for (int i = 1; i <= multiplicador; i++) {
                    System.out.println(num + " x " + i + " = " + (num * i));

                }
            } else if (opcao == 3) {
                System.out.println("saindo...");
                break;
            } else {
                System.out.println("Número invalido.");
            }
        }
        sc.close();
    }
}