package CarlosMagno;

import java.util.Scanner;

public class CMAN12 {
	
	public static void main(String[] args) {
		
		System.out.println("****************************");
		System.out.println("*Aluno: Carlos Magno Alves Nascimento Mat: 0025467*");
		System.out.println("* Classe CMAN12_for - Descrição do Programa*");
		System.out.println("****************************");
		
		System.out.println(" abaixo o restante de código");
		
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número para ver sua tabuada: ");
        int numero = sc.nextInt();

        System.out.println("Tabuada do " + numero + ":");

        
        for (int i = 1; i <= 10; i++) {
            int resultado = numero * i;
            System.out.println(numero + " x " + i + " = " + resultado);
        }

        System.out.println("***************************");
        System.out.println("Fim do programa!");

        sc.close();
		
	}

}
