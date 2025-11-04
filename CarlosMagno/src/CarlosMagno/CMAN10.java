package CarlosMagno;

import java.util.Scanner;

public class CMAN10 {
	
	public static void main(String[]args) {
		System.out.println("************************");
		System.out.println("**Aluno; Carlos Magno Alves Nascimento Mat: 0025467**");
		System.out.println("* Classe CMAN10 -Descrição do programa**");
		System.out.println("*************************");
		
		System.out.println("* abaixo o restante do código*");
		
		Scanner sc = new Scanner(System.in);
        System.out.print("Digite um ano: ");
        int ano = sc.nextInt();

        if ((ano % 4 == 0 && ano % 100 != 0) || (ano % 400 == 0)) {
            System.out.println(ano + " é um ano bissexto");
        } else {
            System.out.println(ano + " não é um ano bissexto");
        }
        sc.close();
	}

}
