package CarlosMagno;

import java.util.Scanner;

public class CMAN15 {
	

	    public static void main(String[] args) {

	        System.out.println("****************************");
	        System.out.println("** Aluno: Carlos Magno Alves Nascimento  Mat: 0025467 **");
	        System.out.println("* Classe CMAN15-FOR - Descrição do programa*");
	        System.out.println("****************************");

	        System.out.println(" abaixo o resultado do código: ");
	        
	        Scanner sc = new Scanner(System.in);

	        System.out.print("Digite um número inteiro para calcular o fatorial: ");
	        int numero = sc.nextInt();

	        
	        if (numero < 0) {
	            System.out.println("Não existe fatorial de número negativo!");
	        } else {
	            long fatorial = 1; 

	            
	            for (int i = 1; i <= numero; i++) {
	                fatorial *= i; 
	            }

	            System.out.println("O fatorial de " + numero + " é: " + fatorial);
	        }

	        System.out.println("****************************");
	        System.out.println("Fim do programa!");
	        sc.close();
	    }
	}



