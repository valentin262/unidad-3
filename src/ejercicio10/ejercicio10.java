package ejercicio10;

import java.util.Scanner;

public class ejercicio10 {
	
	
	static Scanner entrada = new Scanner(System.in);
	
	static String nombre;
	static double precio = 0;
	
	public static void main(String[] args) {
		
		pedirDatos ();
		imprimirEtiquetas ();

	}

	private static void pedirDatos() {
	Scanner entrada = new Scanner(System.in);
	System.out.println("Ingrese su nombre: ");
	
	do {
		
		System.out.println("Ingrese su nombre: ");
		String nombre = entrada.nextLine();
		System.out.println("Ingrese el precio del producto");
		double precProducto = entrada.nextDouble();
		System.out.println("\nSALIR DEL PROGRAMA: ");
		
		
	} while ();
	
	
	
		}

	private static void imprimirEtiquetas() {
		
		
		
		
	}

}
