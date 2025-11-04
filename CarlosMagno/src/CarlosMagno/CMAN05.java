package CarlosMagno;

import java.util.Scanner;

public class CMAN05 {
	
	public static void main(String[] args) {	

		System.out.println("***************************");
		System.out.println("**Aluno; Carlos Magno Alves Nascimento Mat:0025467**");
		System.out.println("* Classe CMAN05 Descrição do programa...*");
		System.out.println("****************************");
		
		System.out.println("abaixo o restante do código");
		
		Scanner sc = new Scanner(System.in);
        System.out.print("Digite a nota: ");
        double nota = sc.nextDouble();
        if (nota >= 6.0) {
            System.out.println("Aprovado!");
        } else {
            System.out.println("Reprovado!");
        }
        sc.close();
		
	}
}
