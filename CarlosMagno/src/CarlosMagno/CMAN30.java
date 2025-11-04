package CarlosMagno;
import java.util.Scanner;
public class CMAN30 {

	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN30 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        Scanner input = new Scanner(System.in);
        int opcao = 0;

        while (opcao != 4) { 
            System.out.println("\n===== MENU =====");
            System.out.println("1 - Somar dois números");
            System.out.println("2 - Subtrair dois números");
            System.out.println("3 - Mostrar uma mensagem");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            
            opcao = input.nextInt(); 

            if (opcao == 1) {
                System.out.print("Digite o primeiro número: ");
                int a = input.nextInt();
                System.out.print("Digite o segundo número: ");
                int b = input.nextInt();
                System.out.println("Resultado da soma: " + (a + b));
            } 
            else if (opcao == 2) {
                System.out.print("Digite o primeiro número: ");
                int a = input.nextInt();
                System.out.print("Digite o segundo número: ");
                int b = input.nextInt();
                System.out.println("Resultado da subtração: " + (a - b));
            } 
            else if (opcao == 3) {
                System.out.println("Olá! Seja bem-vindo ao programa de exemplo!");
            } 
            else if (opcao == 4) {
                System.out.println("Encerrando o programa... 👋");
            } 
            else {
                System.out.println("Opção inválida! Tente novamente.");
            }
        }

        input.close();
            }
}
