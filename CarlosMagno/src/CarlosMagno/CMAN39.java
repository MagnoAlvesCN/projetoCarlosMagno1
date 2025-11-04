package CarlosMagno;

import java.util.Scanner;

public class CMAN39 {

	
	    public static void main(String[] args) {
	    	
	    	System.out.println("*************************");
			System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
			System.out.println("*Classe CMAN39 - Descrição do Programa*");
			System.out.println("*************************");
			
			System.out.println(" abaixo resultado do codigo:");
	    	
	        Scanner entrada = new Scanner(System.in);
	        int numero; 

	        
	        do {
	            System.out.print("Digite um número entre 1 e 5: ");
	            numero = entrada.nextInt();

	            if (numero < 1 || numero > 5) {
	                System.out.println("Número inválido! Tente novamente.\n");
	            }

	        } while (numero < 1 || numero > 5); 

	        System.out.println("Número válido digitado: " + numero);
	        entrada.close();
	    }
	}

	

