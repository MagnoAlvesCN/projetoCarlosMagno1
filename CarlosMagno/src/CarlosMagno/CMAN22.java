package CarlosMagno;

import java.util.Scanner;

public class CMAN22 {

	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN22 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        Scanner input = new Scanner(System.in);
        
        int numero;
        int soma = 0;

        System.out.println("Digite números para somar (digite 0 para encerrar):");
        
        
        numero = input.nextInt();

        
        while (numero != 0) {
            soma += numero; 
            System.out.print("Digite outro número (ou 0 para sair): ");
            numero = input.nextInt(); 
        }

        System.out.println("\nA soma dos números digitados é: " + soma);
        
        input.close();
	}
}
