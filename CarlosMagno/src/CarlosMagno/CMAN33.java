package CarlosMagno;

import java.util.Scanner;

public class CMAN33 {
	
	    public static void main(String[] args) {
	    	
	    	System.out.println("*************************");
			System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
			System.out.println("*Classe CMAN33 - Descrição do Programa*");
			System.out.println("*************************");
			
			System.out.println(" abaixo resultado do codigo:");
	    	
	        Scanner entrada = new Scanner(System.in);
	        int opcao = 0; 

	        while (opcao != 2) {
	            System.out.println("==== MENU ====");
	            System.out.println("1 - Mensagem");
	            System.out.println("2 - Sair");
	            System.out.print("Escolha uma opção: ");
	            
	            opcao = entrada.nextInt(); 
	            
	            if (opcao == 1) {
	                System.out.println("Você escolheu a mensagem!");
	                System.out.println(); 
	            } else if (opcao == 2) {
	                System.out.println("Saindo do programa... Até mais!");
	            } else {
	                System.out.println("Opção inválida! Tente novamente.\n");
	            }
	        }

	        entrada.close();
	    }
	}

