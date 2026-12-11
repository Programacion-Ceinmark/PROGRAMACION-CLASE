package tema_3_repasoMix;

import java.util.Iterator;
import java.util.Scanner;

public class AgendaNombres {

	// añadir contactos
	public static boolean anadirContactos(String[] contactos, String nombre) {
		// poner el nombre introducido en el primer "null" que encuentre en la lista
		for (int i = 0; i < contactos.length; i++) {
			if (contactos[i] == null) {
				contactos[i] = nombre;
				return true;
			}
		}
		return false; // agenda llena
	}

	public static void buscarPorInicial(String[] contactos, char letra_buscada) {
		char letraMinus = Character.toLowerCase(letra_buscada);
		boolean encontrada = false; // controla sí se encuentra o no algún contacto con esa letra
		System.out.println();
		for (int i = 0; i < contactos.length; i++) {
			if (contactos[i] != null && contactos[i].toLowerCase().charAt(0) == letraMinus ) {
				System.out.println("- " + contactos[i]);
				encontrada = true;
			}	
		}
		if (!encontrada) {
			System.out.println("No existe contacto alguno con la inicial '" + letra_buscada + "'.");
		}
		
	}
	
	public static boolean eliminarContacto(String[] contactos, String nombre) {
		for (int i = 0; i < contactos.length; i++) {
			if (contactos[i] != null && contactos[i].equalsIgnoreCase(nombre)) {
				contactos[i] = null;
				return true;
			}
		}
		return false;
	}
	
	public static void mostrarContactos(String[] contactos) {
		int contadorContactos = 0;
		for (int i = 0; i < contactos.length; i++) {
			System.out.print("--> " + contactos[i]);
			contadorContactos++;
		}
		System.out.println("\nContactos totales: " + contadorContactos + " / " + contactos.length);
		
	}
	
	public static void main(String[] args) {
		Scanner teclado = new Scanner(System.in);
		// monto la lista de contactos
		String[] agenda = new String[10];

		int opcion;

		// monto el menú con tantas opciones cómo métodos tenga
		do {
			System.out.println("\n GESTOR DE CONTACTOS");
			System.out.println("1. Añadir contacto");
			System.out.println("2. Buscar por inicial");
			System.out.println("3. Eliminar contacto");
			System.out.println("4. Mostrar contactos");
			System.out.println("0. Salir");

			System.out.print("Elige una de las opciones: ");
			opcion = teclado.nextInt();
			teclado.nextLine();
			switch (opcion) {
			case 1:
				System.out.print("Nombre del contacto a añadir: ");
				String contacto = teclado.nextLine();
				if (anadirContactos(agenda, contacto)) {
					System.out.println("Contacto guardado con éxito!");
				} else {
					System.out.println("Error: agenda completa!");
				}
				break;
				
			case 2:
				
				System.out.print("Introduce la incial a buscar:");
				char letra = teclado.nextLine().charAt(0);
				buscarPorInicial(agenda, letra);
				break;
				
			case 3:
				
				System.out.print("Introduce el nombre del contacto a eliminar: ");
				String nombre_a_Borrar = teclado.nextLine();
				if (eliminarContacto(agenda, nombre_a_Borrar)) {
					System.out.println("Contacto borrado!");
				}else {
					System.out.println("No se ha encontrado ese contacto");
				}
				break;
				
			case 4:
				
				mostrarContactos(agenda);
				
			case 0:
//			default:
//				System.out.println("Opción inválida!");
			}
		} while (opcion != 0);

		teclado.close();
	}
}
