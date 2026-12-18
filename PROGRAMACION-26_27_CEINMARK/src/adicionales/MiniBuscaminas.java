package adicionales;

import java.util.Random;
import java.util.Scanner;

public class MiniBuscaminas {

	public static void colocarMinas(char[][] tablero, int minasAcolocar) {
		
		// iniciarlizar tablero con 0 minas (todo ''
		for (int i = 0; i < tablero.length; i++) { // recorro filas
			for (int j = 0; j < tablero[i].length; j++) { // recorro columnas
				tablero[i][j] = '·'; // lleno con vacío
			}
		}
		
		// Creación del objeto Random
		Random generador = new Random();
		int minasColocadas = 0;
		// filas * columnas
		int totalCasillas = tablero.length * tablero[0].length;
		
		while(minasColocadas < minasAcolocar && minasColocadas < totalCasillas) {
			// localización de las coordenadas aleatorias en las que 
			// el objeto Random pone una mina
			int filaAleatoria = generador.nextInt(tablero.length);
			int colAleatoria = generador.nextInt(tablero[filaAleatoria].length);
			
			// solo colocar mina y sumar al contador de minas
			// en caso de qué no hubiese una antes
			// comprueba que en esa casilla haya '·'
			if (tablero[filaAleatoria][colAleatoria] != '*') {
				tablero[filaAleatoria][colAleatoria] = '*';
				minasColocadas++;
			}
		}
	}

	public static void main(String[] args) {
		final int FILAS = 6;
		final int COLUMNAS = 6;
		final int MIN_MINAS = 1;
		final int MAX_MINAS = 20;
		
		Scanner teclado = new Scanner(System.in);
		
		char[][] tablero = new char[FILAS][COLUMNAS];
		
		// al iniciar el juego tenemos 0 minas en el mapa
		int minas = 0;
		// un booleano que controle si puede o no colocar mina
		boolean entradaValida = false;
		do {
			System.out.print("¿Cuantas minas quieres colocar? "
					+ "(min. " + MIN_MINAS + ", max. " + MAX_MINAS + 
					"): ");
			if (teclado.hasNextInt()) { // si le metemos un entero hace lo de dentro
				minas = teclado.nextInt();
				if (minas >= MIN_MINAS && minas <= MAX_MINAS) {
					entradaValida = true;
				} else {
					System.out.println("Error: el nº de minas debe estar entre " + 
							MIN_MINAS + " y " + MAX_MINAS);
				}				
			}else {
				System.out.println("Error: introduce un nº valido!!");
				teclado.next();
			}
		} while (!entradaValida);
		
		colocarMinas(tablero, minas);
	}
}
