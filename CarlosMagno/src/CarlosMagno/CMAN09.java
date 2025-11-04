package CarlosMagno;

import java.util.Scanner;

public class CMAN09 {
	public static void main(String[] args) {
		
		System.out.println("**************************");
		System.out.println("**Aluno: Carlos Magno Alves Nacimento Mat: 0025467*");
		System.out.println("* Classe CMAN09 - Descrição do programa...*");
		System.out.println("*************************");
		
		System.out.println("* abaixo o restante do código*");
		
		Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro número: ");
        int num1 = sc.nextInt();
        System.out.print("Digite o segundo número: ");
        int num2 = sc.nextInt();
        System.out.print("Digite o terceiro número: ");
        int num3 = sc.nextInt();

        if (num1 <= num2 && num2 <= num3) {
            System.out.println(num1 + ", " + num2 + ", " + num3);
        } else if (num1 <= num3 && num3 <= num2) {
            System.out.println(num1 + ", " + num3 + ", " + num2);
        } else if (num2 <= num1 && num1 <= num3) {
            System.out.println(num2 + ", " + num1 + ", " + num3);
        } else if (num2 <= num3 && num3 <= num1) {
            System.out.println(num2 + ", " + num3 + ", " + num1);
        } else if (num3 <= num1 && num1 <= num2) {
            System.out.println(num3 + ", " + num1 + ", " + num2);
        } else {
            System.out.println(num3 + ", " + num2 + ", " + num1);
        }
        sc.close();
		
	}

}
