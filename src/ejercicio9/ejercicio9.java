package ejercicio9;

import java.util.Scanner;

import java.util.Scanner;

public class ejercicio9 {
	
	static Scanner entrada = new Scanner(System.in);
	 
	static int opciones = 0;
	static int punt1 = 0;
	static int puntMax = 0;
	 
	public static void main(String[] args) {

		
		 
		ejecutandoMenu ();
		
		 
		

		

	private static void validarIngreso() {
		
		
	}

	private static void muestreMejorPuntaje() {
		
		System.out.println("La cantidad total de puntaje fue " + puntMax);
	}

	private static void ingresePuntaje() {
		
		System.out.println("Ingrese su puntaje");
		punt1 = entrada.nextInt();

		if (punt1 > puntMax) {

	
		   puntMax = punt1;
	}

	private static void ejecutandoMenu() {
		
		do {
			System.out.println("Bienvenido");
			System.out.println("1- Ingrese la cantidad de puntos");
			System.out.println("2- ingrese el puntaje maximo");
			System.out.println("3- salida");

			opciones = entrada.nextInt();

			
			
			switch (opciones) {

			case 1:
				ingresePuntaje();
					
				
				}
				break;
				
			case 2:
				
				muestreMejorPuntaje ();
				
				break;
			case 3:
				
				System.out.println("Saliste del menu");
				break;

			default:

				System.out.println("Valor incorrecto");

			}

		} while (opciones != 3);

	

}
	}

