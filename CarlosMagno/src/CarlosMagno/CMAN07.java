package CarlosMagno;

import java.util.Scanner;

public class CMAN07 {
	
	public static void main(String[]args) {
		
		System.out.println("***************************");
	    System.out.println("** Aluno: Carlos Magno Alves Nascimento  Mat: 0025467 **");
	    System.out.println("* Classe CMAN07 - Descrição do programa... *");
	    System.out.println("***************************");
		
	    System.out.println("Abaixo o restante do código:");
		
	    Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro lado: ");
        double a = sc.nextDouble();
        System.out.print("Digite o segundo lado: ");
        double b = sc.nextDouble();
        System.out.print("Digite o terceiro lado: ");
        double c = sc.nextDouble();

        if (a + b > c && b + c > a && a + c > b && a > 0 && b > 0 && c > 0) {
            System.out.println("Triângulo válido");
        } else {
            System.out.println("Triângulo inválido");
        }
        sc.close();
	}

}
