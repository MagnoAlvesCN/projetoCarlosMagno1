package CarlosMagno;

import java.util.Scanner;

public class CMAN20 {
	
	public static void main(String[] args) {

        System.out.println("****************************");
        System.out.println("** Aluno: Carlos Magno Alves Nascimento  Mat: 0025467 **");
        System.out.println("* Classe CMAN20-For - Descrição do programa*");
        System.out.println("****************************");

        System.out.println(" abaixo o resultado do código: ");
	
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a quantidade de termos da sequência de Fibonacci: ");
        int n = sc.nextInt();

        if (n <= 0) {
            System.out.println("Informe um número maior que zero.");
        } else {
            System.out.println("Os " + n + " primeiros termos da sequência de Fibonacci são:");
            int a = 0; 
            int b = 1; 

            for (int i = 1; i <= n; i++) {
                System.out.print(a + " "); 
                int proximo = a + b; 
                a = b; 
                b = proximo;
            }
            System.out.println(); 
        }
        System.out.println("****************************");
        System.out.println("Fim do programa!");
        sc.close();
        
        
	}

}
