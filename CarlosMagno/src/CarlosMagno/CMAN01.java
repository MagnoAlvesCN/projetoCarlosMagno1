package CarlosMagno;

import java.util.Scanner;

public class CMAN01 {

	public static void main(String[] args) {
		
    System.out.println("*********************************");
    System.out.println("* Aluno:Carlos Magno Alves Nascimento Mat: 0025467");
    System.out.println("*Classe CMAN01 -Descrição do progama....");
    System.out.println("*********************************");
    
    
    System.out.println("abaixo o restante do código");
    
    Scanner sc = new Scanner (System.in);
    
    System.out.println(" Digite um numero: ");
    int numero = sc.nextInt();
    if (numero >= 0) {
    	System.out.println("Numero positivo");
    	
    } else {
    	System.out.println("numero negativo");
    	
    }
    sc.close();
    
    
    
    
	}

}
