package CarlosMagno;

import java.util.Scanner;

public class CMAN37 {

	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN37 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        Scanner entrada = new Scanner(System.in);
        int numero;
        int soma = 0; 

        System.out.println("Digite números para somar. O programa termina quando você digitar um múltiplo de 10.\n");

        
        while (true) {
            System.out.print("Digite um número: ");
            numero = entrada.nextInt();

            
            if (numero % 10 == 0) {
                System.out.println("\nNúmero múltiplo de 10 digitado! Encerrando...");
                break; 
            }
            soma += numero; 
        }

        System.out.println("Soma total dos números digitados: " + soma);

        entrada.close();
    }
	
}
