package CarlosMagno;

public class CMAN28 {

	public static void main(String[] args) {
		
		System.out.println("*************************");
		System.out.println("* Aluno: Carlos magno Alves Nascimento Mat: 0025467* ");
		System.out.println("*Classe CMAN28 - Descrição do Programa*");
		System.out.println("*************************");
		
		System.out.println(" abaixo resultado do codigo:");
		
        int numero = 1;
        int soma = 0;

        
        while (numero <= 100) {
            if (numero % 2 == 0) { 
                soma += numero;    
            }
            numero++; 
        }

        System.out.println("A soma dos números pares entre 1 e 100 é: " + soma);
    }
}
