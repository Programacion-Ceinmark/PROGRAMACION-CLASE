package tema_3_repasoMix;

import java.util.Scanner;

public class NotasClase {

	public static void rellenarNotas(double[] notas, Scanner t) {
		for (int i = 0; i < notas.length; i++) {
			double nota;
			do {
				System.out.println("Introduce la nota del alumno " + (i + 1) + " (0-10): ");
				nota = t.nextDouble();
				if (nota < 0 || nota > 10) {
					System.out.println("ERROR: la nota debe de estar entre 0 y 10.");
				}
			} while (nota < 0 || nota > 10);
			notas[i] = nota;
		}
	}

	public static double calcularMedia(double[] notas) {
		double suma_notas = 0;
		for (int i = 0; i < notas.length; i++) {
			suma_notas += notas[i];
		}
		return suma_notas / notas.length;
	}

	public static double notaMaxima(double[] notas) {
		double nota_max = notas[0]; // asigno como valor maximo la primera nota
		for (int i = 1; i < notas.length; i++) {
			if (notas[i] > nota_max) {
				nota_max = notas[i];
			}
		}
		return nota_max;
	}

	public static double notaMinima(double[] notas) {
		double nota_min = notas[0]; // asigno como valor maximo la primera nota
		for (int i = 1; i < notas.length; i++) {
			if (notas[i] < nota_min) {
				nota_min = notas[i];
			}
		}
		return nota_min;
	}

	public static int contarAprobados(double[] notas) {
		// creamos un contador para los aprobados
		int aprobados = 0;
		for (int i = 0; i < notas.length; i++) {
			if (notas[i] >= 5.0) {
				aprobados++;
			}
		}
		return aprobados;
	}

	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		int alumnos;
		do {
			System.out.print("¿Cuantos alumnos hay en clase?: ");
			alumnos = teclado.nextInt();
			if (alumnos <= 0) {
				System.out.println("No tienes alumnos en clase, mete alumnos");
			}
		} while (alumnos <= 0);

		double[] lista_notas = new double[alumnos];

		rellenarNotas(lista_notas, teclado);
		System.out.printf("Media de la clase: %.2f%n", calcularMedia(lista_notas));
		System.out.printf("Nota máxima: %.2f%n", notaMaxima(lista_notas));
		System.out.printf("Nota mínima: %.2f%n", notaMinima(lista_notas));
		System.out.println("Total de aprobados: " + contarAprobados(lista_notas));
		teclado.close();
	}

}
