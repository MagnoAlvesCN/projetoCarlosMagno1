package CarlosMagno;

import java.util.Scanner;

public class CMAN08 {
	
	public static void main(String[] args) {
		System.out.println("***************************");
	    System.out.println("** Aluno: Carlos Magno Alves Nascimento  Mat: 0025467 **");
	    System.out.println("* Classe CMAN08 - Descrição do programa...*");
	    System.out.println("***************************");
		
	    System.out.println("Abaixo o restante do código:");
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Digite o usuario;");
		String usuario = sc.nextLine();
		System.out.println("Digite a senha");
		String senha = sc.nextLine();
		
		if (usuario.equals("admin") && senha.equals("1234")) {
            System.out.println("Login bem-sucedido!");
        } else {
            System.out.println("Usuário ou senha inválidos!");
        }
        sc.close();
		
	}

}
