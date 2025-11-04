package CarlosMagno;

import java.util.Scanner;

public class CMAN23 {
	
	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN23 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        Scanner input = new Scanner(System.in);

        final String SENHA_CORRETA = "1234"; 
        String senhaDigitada = "";

        System.out.print("Digite a senha: ");
        senhaDigitada = input.nextLine();

        
        while (!senhaDigitada.equals(SENHA_CORRETA)) {
            System.out.println("Senha incorreta! Tente novamente.");
            System.out.print("Digite a senha: ");
            senhaDigitada = input.nextLine();
        }

        System.out.println("✅ Senha correta! Acesso permitido.");

        input.close();
	}
	
}
