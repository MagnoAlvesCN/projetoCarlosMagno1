package CarlosMagno;

import java.util.Scanner;

public class CMAN40 {


	    public static void main(String[] args) {
	    	
	    	System.out.println("*************************");
			System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
			System.out.println("*Classe CMAN40 - Descrição do Programa*");
			System.out.println("*************************");
			
			System.out.println(" abaixo resultado do codigo:");
	    	
	        Scanner entrada = new Scanner(System.in);
	        int numero;
	        int maior = Integer.MIN_VALUE; 

	        System.out.println("Digite números positivos (para encerrar, digite um número negativo):\n");

	        
	        while (true) {
	            System.out.print("Digite um número: ");
	            numero = entrada.nextInt();

	            if (numero < 0) { 
	                break;
	            }

	            if (numero > maior) {
	                maior = numero; 
	            }
	        }

	        if (maior == Integer.MIN_VALUE) {
	            System.out.println("\nNenhum número positivo foi digitado.");
	        } else {
	            System.out.println("\nO maior número digitado foi: " + maior);
	        }

	        entrada.close();
	    }
	}

	

