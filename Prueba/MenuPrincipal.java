import java.util.Scanner;

public class MenuPrincipal {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		BibliotecaService biblioteca = new BibliotecaService();

		int opcion = -1;

		System.out.println("Bienvenido al sistema de biblioteca!");
		System.out.println();

		// el menu se repite hasta que el usuario elija salir (0)
		while (opcion != 0) {

			System.out.println("============================================");
			System.out.println("   sistema BIBLIOTECA BST - Menu Principal	");
			System.out.println("============================================");
			System.out.println("  1. Registrar nuevo libro");
			System.out.println("  2. Buscar libro por autor");
			System.out.println("  3. Buscar libro por ISBN");
			System.out.println("  4. Eliminar libro del catalogo");
			System.out.println("  5. Listar libros (InOrden - alfabetico)");
			System.out.println("  6. Listar libros (PreOrden - estructura)");
			System.out.println("  7. Listar libros (PostOrden)");
			System.out.println("  8. Registrar prestamo de libro");
			System.out.println("  9. Registrar devolucion de libro");
			System.out.println(" 10. Listar libros disponibles");
			System.out.println(" 11. Listar libros prestados");
			System.out.println(" 12. Buscar libros por categoria");
			System.out.println(" 13. Estadisticas del catalogo");
			System.out.println("  0. Salir");
			System.out.println("============================================");
			System.out.print("Seleccione una opcion: ");

			// verificar que la entrada sea un numero
			if (sc.hasNextInt()) {
				opcion = sc.nextInt();
				sc.nextLine(); // limpiar el buffer
			} else {
				System.out.println("Por favor ingrese un numero valido");
				sc.nextLine();
				continue;
			}

			System.out.println();

			// procesar la opcion elegida
			if (opcion == 1) {
				// registrar libro nuevo
				System.out.println("--- Registrar nuevo libro ---");
				System.out.print("ISBN: ");
				String isbn = sc.nextLine();
				System.out.print("Titulo: ");
				String titulo = sc.nextLine();
				System.out.print("Autor (Apellido, Nombre): ");
				String autor = sc.nextLine();
				System.out.print("Editorial: ");
				String editorial = sc.nextLine();
				System.out.print("Anio de publicacion: ");
				int anio = 0;
				if (sc.hasNextInt()) {
					anio = sc.nextInt();
					sc.nextLine();
				} else {
					System.out.println("Anio invalido, se usara 2000 por defecto");
					sc.nextLine();
					anio = 2000;
				}
				System.out.print("Categoria: ");
				String categoria = sc.nextLine();

				biblioteca.registrarLibro(isbn, titulo, autor, editorial, anio, categoria);

			} else if (opcion == 2) {
				// buscar por autor
				System.out.println("--- Buscar libro por autor ---");
				System.out.print("Ingrese el nombre del autor: ");
				String autor = sc.nextLine();
				biblioteca.buscarPorAutor(autor);

			} else if (opcion == 3) {
				// buscar por isbn
				System.out.println("--- Buscar libro por ISBN ---");
				System.out.print("Ingrese el ISBN: ");
				String isbn = sc.nextLine();
				biblioteca.buscarPorIsbn(isbn);

			} else if (opcion == 4) {
				// eliminar libro
				System.out.println("--- Eliminar libro ---");
				System.out.print("Ingrese el autor del libro a eliminar: ");
				String autor = sc.nextLine();
				System.out.print("Esta seguro que desea eliminar el libro? (s/n): ");
				String confirmacion = sc.nextLine();
				if (confirmacion.equals("s") || confirmacion.equals("S")) {
					biblioteca.eliminarLibro(autor);
				} else {
					System.out.println("Operacion cancelada");
				}

			} else if (opcion == 5) {
				// listar inorden
				System.out.println("--- Lista de libros en orden alfabetico ---");
				biblioteca.listarTodosInOrden();

			} else if (opcion == 6) {
				// listar preorden
				System.out.println("--- Lista de libros (PreOrden) ---");
				biblioteca.listarPreOrden();

			} else if (opcion == 7) {
				// listar postorden
				System.out.println("--- Lista de libros (PostOrden) ---");
				biblioteca.listarPostOrden();

			} else if (opcion == 8) {
				// registrar prestamo
				System.out.println("--- Registrar prestamo ---");
				System.out.print("Autor del libro: ");
				String autor = sc.nextLine();
				System.out.print("Nombre del estudiante: ");
				String estudiante = sc.nextLine();
				biblioteca.registrarPrestamo(autor, estudiante);

			} else if (opcion == 9) {
				// registrar devolucion
				System.out.println("--- Registrar devolucion ---");
				System.out.print("Autor del libro a devolver: ");
				String autor = sc.nextLine();
				biblioteca.registrarDevolucion(autor);

			} else if (opcion == 10) {
				// listar disponibles
				biblioteca.listarDisponibles();

			} else if (opcion == 11) {
				// listar prestados
				biblioteca.listarPrestados();

			} else if (opcion == 12) {
				// buscar por categoria
				System.out.println("--- Buscar por categoria ---");
				System.out.print("Ingrese la categoria: ");
				String categoria = sc.nextLine();
				biblioteca.buscarPorCategoria(categoria);

			} else if (opcion == 13) {
				// ver estadisticas
				biblioteca.mostrarEstadisticas();

			} else if (opcion == 0) {
				System.out.println("Saliendo del programa... hasta luego!");

			} else {
				System.out.println("Opcion no valida, intente de nuevo");
			}

			System.out.println(); // espacio entre opciones
		}

		sc.close();
	}
}