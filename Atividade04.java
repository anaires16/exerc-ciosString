package atividadesString;

import java.util.Scanner;

public class Atividade04 {

	public static void main(String[] args) {
		
		String frase = " ";
		String frase1 = "Olá mundo!";
		Scanner ler = new Scanner(System.in);
		
		
		System.out.println("Insira a frase: ");
		frase = ler.next();
		
		int tamanho = frase.length() ;
		System.out.println("tamanho da string: "+ tamanho);
		
		
		System.out.println("Posição do caractere: ");
		int posição = ler.nextInt();
		char letra = frase.charAt(posição);
		System.out.println("Caractere: "+ letra);
		
		
		if (frase.equals(frase1)) {
			System.out.println("As palavras são iguais!");
		}
		else {
			System.out.println("As palavras não são iguais!");
		}
				

	}

}
