package CarlosMagno;

import java.util.Scanner;

public class CMAN27 {
	
	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN27 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        Scanner input = new Scanner(System.in);

        int contador = 1;     
        int impares = 0;      

        while (contador <= 10) {
            System.out.print("Digite o " + contador + "º número: ");
            int numero = input.nextInt();

            if (numero % 2 != 0) { 
                impares++;
            }

            contador++; 
        }

        System.out.println("\nQuantidade de números ímpares digitados: " + impares);

        input.close();
	}

}
