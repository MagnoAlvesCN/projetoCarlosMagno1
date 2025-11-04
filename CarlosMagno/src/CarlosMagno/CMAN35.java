package CarlosMagno;

import java.util.Scanner;

public class CMAN35 {
	 public static void main(String[] args) {
		 
		 System.out.println("*************************");
			System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
			System.out.println("*Classe CMAN35 - Descrição do Programa*");
			System.out.println("*************************");
			
			System.out.println(" abaixo resultado do codigo:");
		 
	        Scanner entrada = new Scanner(System.in);
	        int numero; 

	        
	        do {
	            System.out.print("Digite um número positivo: ");
	            numero = entrada.nextInt();

	            if (numero <= 0) {
	                System.out.println("Número inválido! Tente novamente.\n");
	            }

	        } while (numero <= 0); 

	        System.out.println("Número válido digitado: " + numero);

	        entrada.close();
	        }
          }
