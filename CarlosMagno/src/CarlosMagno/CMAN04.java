package CarlosMagno;

import java.util.Scanner;

public class CMAN04 {

public static void main(String[] args) {	

	System.out.println("***************************");
	System.out.println("**Aluno; Carlos Magno Alves Nascimento Mat:0025467**");
	System.out.println("* Classe CMAN04 descrição do programa...*");
	System.out.println("****************************");
	
	System.out.println("abaixo o restante do código");
	
	Scanner sc = new Scanner(System.in);
    System.out.print("Digite a idade: ");
    int idade = sc.nextInt();
    if (idade >= 16) {
        System.out.println("Pode votar!");
    } else {
        System.out.println("Não pode votar!");
    }
    sc.close();
	
}
	
}
