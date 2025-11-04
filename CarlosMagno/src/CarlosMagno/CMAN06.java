package CarlosMagno;

import java.util.Scanner;

public class CMAN06 {
	
	public static void main(String[] args) {

	System.out.println("***************************");
    System.out.println("** Aluno: Carlos Magno Alves Nascimento  Mat: 0025467 **");
    System.out.println("* Classe CMAN06 - Descrição do programa... *");
    System.out.println("***************************");
	
    System.out.println("Abaixo o restante do código:");
    
    Scanner sc = new Scanner(System.in);
    System.out.print("Digite um número: ");
    int numero = sc.nextInt();
    if (numero % 3 == 0 && numero % 5 == 0) {
        System.out.println("Múltiplo de 3 e 5");
    } else if (numero % 3 == 0) {
        System.out.println("Múltiplo de 3");
    } else if (numero % 5 == 0) {
        System.out.println("Múltiplo de 5");
    } else {
        System.out.println("Não é múltiplo de 3 nem de 5");
    }
    sc.close();
    
    }
	
}
