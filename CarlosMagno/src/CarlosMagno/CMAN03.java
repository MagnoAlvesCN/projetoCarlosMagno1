package CarlosMagno;

import java.util.Scanner;

public class CMAN03 {

    public static void main(String[] args) {
        
        System.out.println("*********************************");
        System.out.println("* Aluno:Carlos Magno Alves Nascimento Mat: 0025467");
        System.out.println("* Classe CMAN03 - Descrição do programa...");
        System.out.println("*********************************");
        
        System.out.println("Abaixo o restante do código:");
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = sc.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = sc.nextInt();

        if (num1 > num2) {
            System.out.println("Maior: " + num1);
        } else if (num2 > num1) {
            System.out.println("Maior: " + num2);
        } else {
            System.out.println("Os números são iguais.");
        }

        sc.close();
    }
}
