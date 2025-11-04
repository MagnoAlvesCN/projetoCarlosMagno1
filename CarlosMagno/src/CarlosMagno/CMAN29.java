package CarlosMagno;

import java.util.Scanner;

public class CMAN29 {
	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN29 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número positivo: ");
        int numero = input.nextInt();

        
        while (numero <= 0) {
            System.out.print("Número inválido! Digite um número positivo: ");
            numero = input.nextInt();
        }

        int contador = 0;
        int temp = numero;

        while (temp > 0) {
            temp = temp / 10; 
            contador++;       
        }

        System.out.println("O número " + numero + " tem " + contador + " dígito(s).");

        input.close();
	}
}
