package CarlosMagno;

import java.util.Scanner;

public class CMAN25 {

	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN25 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
		Scanner input = new Scanner(System.in);
		
		System.out.print("Digite um numero para ver tabuada:");
		
int numero = input.nextInt();
        
        int i = 1; 

        System.out.println("\nTabuada do " + numero + ":");

        
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++; 
        }

        input.close();
		
		
		
	}
	
}
