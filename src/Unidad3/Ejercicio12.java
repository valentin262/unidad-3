package Unidad3;

import java.util.Scanner;

public class Ejercicio12 {

	static Scanner entrada = new Scanner(System.in);
	
	static double resultado = 0;
	static int resultadoInt;
	
	public static void main(String[] args) {
		
	 resultado = fraccionario(resultado);
	
	System.out.println("El resultado es : " + resultado);

	}

	private static double fraccionario(double resultado) {
		
		System.out.println("Ingrese un numero: ");
		resultado = entrada.nextDouble();
		
	    resultadoInt = (int) resultado;
		
		return resultado - resultadoInt; 
		

		
		
	}


	
}
