package Unidad3;

import java.util.Scanner;

public class ejercicio11 {

	static Scanner entrada = new Scanner(System.in);

	static double saldo = 0;

	static int opciones = 0;

	static double DepositarDinero = 0;

	static int retirarDinero = 0;

	static int monto = 0;

	public static void main(String[] args) {

		do {

			mostrarMenu();

			switch (opciones) {
			case 1: {

				System.out.println("Ingresar dinero:");
				break;
			}
			case 2: {

				System.out.println("Depositar dinero");
				break;

			}
			case 3: {

				System.out.println("Retirar Dinero");
				break;

			}
			case 4:

				System.out.println("!Gracias por usar blue bank. Salir del sistema!");
				break;

			default:

				System.out.println("Opcion Invalida");
			}

		} while (opciones != 4);

	}

	private static void verSaldo() {

		System.out.println("Tu saldo actual es : " + saldo);

	}

	private static void depositarDinero() {
		System.out.println("Depositar dinero: ");
		double depositarDinero = entrada.nextDouble();

		if (monto > 0) {

			saldo += monto;

			System.out.println("El monto es correcto");
		} else

			System.out.println("Error: el monto es negativo");
		
		
			
	}

	private static void retirarDinero() {
		System.out.println("Retirar Dinero: ");
		int retirarDinero = entrada.nextInt();

		if (monto <= 0) {
		System.out.println("");
		
		}
	}

	private static void mostrarMenu() {

	}
}
