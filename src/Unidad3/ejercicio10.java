package Unidad3;

import java.util.Scanner;

public class ejercicio10 {

	static Scanner entrada = new Scanner(System.in);

	static String nombre;
	static double precio = 0;

	public static void main(String[] args) {

		pedirDatos(nombre, precio);
		imprimirEtiquetas();

	}

	private static void pedirDatos() {
	Scanner entrada = new Scanner(System.in);
	System.out.println("Ingrese su nombre: ");
	
	do {
		
		System.out.println("Ingrese el nombre del producto: ");
		String nomProducto = entrada.nextLine();
		System.out.println("Ingrese el precio del producto");
		double precProducto = entrada.nextDouble();
		System.out.println("\nSALIR DEL PROGRAMA: ");
		
		
	} while (precio > 0);
	
	System.out.println("EL precio es mayor");

	private static String imprimirEtiquetas(String nombre, double precio) {

		System.out.println("El nombre del producto es: " + nombre);
		System.out.println("El precio del producto es: " + precio);

	}

}
