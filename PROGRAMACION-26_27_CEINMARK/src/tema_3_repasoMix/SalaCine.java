package tema_3_repasoMix;

import java.util.Scanner;

public class SalaCine {

	public static void inicializarSala(char[][] salaCine) {
		for (int i = 0; i < salaCine.length; i++) { // recorro filas
			for (int j = 0; j < salaCine[i].length; j++) { // recorro columnas
				salaCine[i][j] = 'L'; // lleno la sala con asientos libres ('L')
			}
		}
	}

	public static void mostrarSala(char[][] salaCine) {
		System.out.print("   ");
		// recorro las columnas para visualizar "C0 C1 C2..."
		for (int j = 0; j < salaCine[0].length; j++) {
			System.out.print("C" + j + " ");
		}
		System.out.println();

		// recorro las filas para visualizar "F0 F1 F2..."
		for (int i = 0; i < salaCine.length; i++) {
			System.out.print("F" + i + " ");
			for (int j = 0; j < salaCine[i].length; j++) {
				System.out.print(" " + salaCine[i][j] + " ");
			}
			System.out.println();
		}
	}

	// Me deniega la reserva de la butaca cuando bien no exista dicha butaca o esté
	// ocupada.
	public static boolean reservarButaca(char[][] sala, int numFila, int numCol) {
		// Primero comprobamos que exista ese asiento
		if (numFila < 0 || numFila >= sala.length || numCol < 0 || numCol >= sala[0].length) {
			return false;
		}

		// Comprobamos que esté libre ese asiento
		if (sala[numFila][numCol] == 'L') {
			// sobreescribo el valor a 'X' para ocuparlo yo
			sala[numFila][numCol] = 'X';
			return true;
		}
		return false; // la butaca estaba ocupada
	}

	// método para la búsqueda de asientos para mi y los amigos
	public static void buscarAsientosContiguos(char[][] sala, int numAmigos) {
		// recorremos la sala
		for (int i = 0; i < sala.length; i++) {
			// contador para ir comprobando que haya tantos asientos libres (L) seguidos
			// cómo amigos queramos ver la peli
			int asientos_juntos = 0;
			for (int j = 0; j < sala[i].length; j++) {
				if (sala[i][j] == 'L') {
					asientos_juntos++;
					if (asientos_juntos == numAmigos) {
						int colInicio = j - numAmigos + 1;
						System.out.println("Hay " + numAmigos + "asientos libres para tus amig@s "
								+ "desde la ubicación: [F:" + i + ", C: " + colInicio + "]");
						return;
					}
				} else {
					// deja de contar asientos libres juntos
					// en cuanto esté ocupado (haya 'X')
					asientos_juntos = 0;
				}
			}
		}
		System.out.println("No hay " + numAmigos + " butacas libres seguidas");
	}

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		// crear la sala
		char[][] sala = new char[5][8];
		// vaciado de la sala
		inicializarSala(sala);

		int opcion;
		do {
			System.out.println("\n------ MENÚ DEL CINE ------");
			System.out.println("1. Ver estado del cine");
			System.out.println("2. Reservar butaca");
			System.out.println("3. Buscar asientos para amig@s (asientos juntos)");
			System.out.println("4. Salir");
			System.out.print("Opción: ");

			opcion = teclado.nextInt();

			// montado de la lógica del menú
			switch (opcion) {
			case 1:
				mostrarSala(sala);
				break;

			case 2:
				// Pido y guardo las coordenadas de la butaca a reservar
				System.out.print("Fila (0-4): ");
				int fila = teclado.nextInt();
				System.out.print("Columna (0-7): ");
				int columna = teclado.nextInt();
				// llamamos al metodo de reserva para comprobar que este libre
				if (reservarButaca(sala, fila, columna)) {
					System.out.println("Reserva realizada con éxito!");
				} else {
					System.out.println("No se pudo reservar (butaca inexistente o ya ocupada)");
				}
				break;

			case 3:
				System.out.println("¿Cuantos amigos sois?: ");
				int amigos = teclado.nextInt();
				buscarAsientosContiguos(sala, amigos);
				break;
				
			case 4:
				System.out.println("Saliendo ...");
				break;

			default:
				System.out.println("Opción incorrecta, escoje un nº del 0 al 4!!!");
			}

		} while (opcion != 4);

	}

}
