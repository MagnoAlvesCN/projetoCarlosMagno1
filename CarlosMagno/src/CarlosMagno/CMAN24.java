package CarlosMagno;

import java.util.Scanner;

public class CMAN24 {

	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN24 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
	
		 Scanner input = new Scanner(System.in);
	        
	        int numero;

	        System.out.print("Digite um número: ");
	        numero = input.nextInt();

	        while (numero <= 0) {
	            System.out.println("Número inválido! Digite um número positivo.");
	            System.out.print("Digite novamente: ");
	            numero = input.nextInt();
	        }

	        System.out.println("✅ Número positivo digitado: " + numero);
	        
	        input.close();
		
	}
}
