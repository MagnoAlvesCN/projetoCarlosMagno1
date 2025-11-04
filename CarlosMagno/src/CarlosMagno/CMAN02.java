package CarlosMagno;

import java.util.Scanner;

public class CMAN02 {

    public static void main(String[] args) {
        
        System.out.println("*********************************");
        System.out.println("* Aluno:Carlos Magno Alves Nascimento Mat: 0025467");
        System.out.println("* Classe CMAN02 - Descrição do programa...");
        System.out.println("*********************************");
        
        System.out.println("Abaixo o restante do código:");
        
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Digite um número: ");
        int numero = sc.nextInt();  
        
        if (numero % 2 == 0) {
            System.out.println("O número é par.");
        } else {
            System.out.println("O número é ímpar.");
        }
        
        
        sc.close();
    }
}
