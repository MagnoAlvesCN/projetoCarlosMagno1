package CarlosMagno;

import java.util.Scanner;

public class CMAN34 {

	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN34 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        Scanner entrada = new Scanner(System.in);
        int senha; 

        
        do {
            System.out.print("Digite a senha: ");
            senha = entrada.nextInt();

            if (senha != 1111) {
                System.out.println("Senha incorreta! Tente novamente.\n");
            }
        } while (senha != 1111); 

        System.out.println("Acesso liberado!");

        entrada.close();
    }
	
}
