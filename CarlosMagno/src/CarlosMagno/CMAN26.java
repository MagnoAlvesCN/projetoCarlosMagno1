package CarlosMagno;

import java.util.Scanner;

public class CMAN26 {
	
	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN26 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        Scanner input = new Scanner(System.in);

        System.out.print("Digite um número: ");
        int numero = input.nextInt();

        int i = 2; 
        boolean primo = true; 

        
        if (numero < 2) {
            primo = false;
        } else {
            
            while (i <= numero / 2) {
                if (numero % i == 0) {
                    primo = false; 
                    break; 
                }
                i++;
            }
        }
        
        if (primo) {
            System.out.println("✅ O número " + numero + " é primo.");
        } else {
            System.out.println("❌ O número " + numero + " não é primo.");
        }

        input.close();
        
          }
       }
	


