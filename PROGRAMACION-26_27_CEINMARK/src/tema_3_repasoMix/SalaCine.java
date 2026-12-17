package tema_3_repasoMix;

import java.util.Scanner;

public class SalaCine {

	public static void inicializarSala(char[][] salaCine) {
		for (int i = 0; i < salaCine.length; i++) { // recorro filas
			for (int j = 0; j < salaCine.length; j++) { // recorro columnas
				salaCine[i][j] = 'L'; // lleno la sala con asientos libres ('L')
			}
		}
	}

	public static void mostrarSala(char[][] salaCine) {
		// recorro las columnas para visualizar "C0	 C1  C2..."
		for (int j = 0; j < salaCine[0].length; j++) {
			System.out.print("C" + j + " ");
		}
		System.out.println();
		
		// recorro las filas para visualizar "F0  F1  F2..."
		for (int i = 0; i < salaCine.length; i++) {
			System.out.print("F" + i + " ");
			for (int j = 0; j < salaCine[i].length; j++) {
				System.out.print(" " + salaCine[i][j] + " ");
			}
			System.out.println();
		}
	}
	
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		// crear la sala
		char[][] sala = new char[5][8];
		// vaciado de la sala
		inicializarSala(sala);
		mostrarSala(sala);
		

	}

}
