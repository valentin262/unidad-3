package Unidad3;

import java.util.Scanner;

public class Ejercicio13 {

	static Scanner entrada = new Scanner(System.in);

	public static void main(String[] args) {

		
		
		System.out.println("Ingrese una frase: ");
		String frase = entrada.nextLine().toLowerCase();

		int cantVocales = frase.length();
		int sumVocales = 0;
		
		contadorVocales(frase, sumVocales, cantVocales);
	}


	private static int contadorVocales (String frase, int sumVocales, int cantVocales) {

		
		for (int i = 0; i < cantVocales; i++) {

			if (frase.charAt(i) == 'a' || frase.charAt(i) == 'e' || frase.charAt(i) == 'i' || frase.charAt(i) == 'o'
					|| frase.charAt(i) == 'u') {
				sumVocales++;

			
			
			}

		}

		System.out.println("La cantidad de vocales son: " + sumVocales);

		return sumVocales;	
	}

}
