package CarlosMagno;

import java.util.Scanner;

public class CMAN38 {


	    public static void main(String[] args) {
	    	
	    	System.out.println("*************************");
			System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
			System.out.println("*Classe CMAN38 - Descrição do Programa*");
			System.out.println("*************************");
			
			System.out.println(" abaixo resultado do codigo:");
	    	
	        Scanner entrada = new Scanner(System.in);
	        char opcao; 

	        
	        do {
	            System.out.println("===== MENU PRINCIPAL =====");
	            System.out.println("1 - Opção 1");
	            System.out.println("2 - Opção 2");
	            System.out.println("3 - Opção 3");
	            System.out.println("==========================");
	            System.out.print("Deseja sair? (s/n): ");
	            
	            opcao = entrada.next().toLowerCase().charAt(0); 

	            if (opcao != 's') {
	                System.out.println("\nVocê escolheu continuar!\n");
	            }

	        } while (opcao != 's'); 

	        System.out.println("Programa encerrado. Até logo!");
	        entrada.close();
	    }
	}

	

