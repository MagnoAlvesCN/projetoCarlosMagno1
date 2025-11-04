package CarlosMagno;

import java.util.Scanner;

public class CMAN19 {
	public static void main(String[] args) {

        System.out.println("****************************");
        System.out.println("** Aluno: Carlos Magno Alves Nascimento  Mat: 0025467 **");
        System.out.println("* Classe CMAN19-For - Descrição do programa*");
        System.out.println("****************************");

        System.out.println(" abaixo o resultado do código: ");

	Scanner sc = new Scanner(System.in);

    System.out.print("Digite um número inteiro: ");
    
    int numero = sc.nextInt();

    if (numero <= 1) {
        System.out.println(numero + " não é primo.");
    } else {
        boolean primo = true;

        
        for (int i = 2; i <= numero / 2; i++) {
            if (numero % i == 0) {
                primo = false;
                break; 
 
            }
        }

        if (primo) {
            System.out.println(numero + " é primo.");
        } else {
            System.out.println(numero + " não é primo.");
        }
    }

    System.out.println("****************************");
    System.out.println("Fim do programa!");
    sc.close();
}
}
        