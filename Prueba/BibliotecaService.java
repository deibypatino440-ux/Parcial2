// esta clase maneja todas las operaciones de la biblioteca
public class BibliotecaService {

	ArbolBST arbol;

	public BibliotecaService() {
		arbol = new ArbolBST();
		// cargo los libros de prueba al iniciar
		cargarLibrosDePrueba();
	}

	// cargo 8 libros de prueba para probar el sistema
	public void cargarLibrosDePrueba() {
		Libro l1 = new Libro("978-0-06", "Cien Anos de Soledad", "Garcia M., Gabriel", "Sudamericana", 1967, "Literatura");
		Libro l2 = new Libro("978-0-07", "Ficciones", "Borges, Jorge L.", "Sur", 1944, "Ficcion");
		Libro l3 = new Libro("978-0-08", "Rayuela", "Cortazar, Julio", "Sudamericana", 1963, "Literatura");
		Libro l4 = new Libro("978-0-09", "La Casa de los Espiritus", "Allende, Isabel", "Plaza & Janes", 1982, "Ficcion");
		Libro l5 = new Libro("978-0-10", "Veinte Poemas de Amor", "Neruda, Pablo", "Nascimento", 1924, "Poesia");
		Libro l6 = new Libro("978-0-11", "Desolacion", "Mistral, Gabriela", "Instituto Hisp.", 1922, "Poesia");
		Libro l7 = new Libro("978-0-12", "La Ciudad y los Perros", "Vargas Ll., Mario", "Seix Barral", 1963, "Literatura");
		Libro l8 = new Libro("978-0-13", "Pedro Paramo", "Rulfo, Juan", "FCE", 1955, "Literatura");

		arbol.insertar(l1);
		arbol.insertar(l2);
		arbol.insertar(l3);
		arbol.insertar(l4);
		arbol.insertar(l5);
		arbol.insertar(l6);
		arbol.insertar(l7);
		arbol.insertar(l8);

		System.out.println("Libros de prueba cargados correctamente");
	}

	// registrar un libro nuevo
	public void registrarLibro(String isbn, String titulo, String autor, String editorial, int anio, String categoria) {
		// verificar que los datos no esten vacios
		if (isbn.equals("") || titulo.equals("") || autor.equals("")) {
			System.out.println("ERROR: isbn, titulo y autor son obligatorios");
			return;
		}

		Libro nuevoLibro = new Libro(isbn, titulo, autor, editorial, anio, categoria);
		arbol.insertar(nuevoLibro);
		System.out.println("Libro registrado correctamente!");
	}

	// buscar un libro por el nombre del autor
	public void buscarPorAutor(String autor) {
		if (autor.equals("")) {
			System.out.println("ERROR: debe ingresar un autor");
			return;
		}

		Libro encontrado = arbol.buscar(autor);
		if (encontrado == null) {
			System.out.println("No se encontro ningun libro del autor: " + autor);
		} else {
			System.out.println("Libro encontrado:");
			encontrado.mostrarInfo();
		}
	}

	// buscar por isbn
	public void buscarPorIsbn(String isbn) {
		if (isbn.equals("")) {
			System.out.println("ERROR: debe ingresar un isbn");
			return;
		}

		Libro encontrado = arbol.buscarPorIsbn(isbn);
		if (encontrado == null) {
			System.out.println("No se encontro ningun libro con el ISBN: " + isbn);
		} else {
			System.out.println("Libro encontrado:");
			encontrado.mostrarInfo();
		}
	}

	// eliminar un libro
	public void eliminarLibro(String autor) {
		if (autor.equals("")) {
			System.out.println("ERROR: debe ingresar el autor");
			return;
		}
		boolean resultado = arbol.eliminar(autor);
		if (resultado == true) {
			System.out.println("Libro eliminado correctamente!");
		}
	}

	// registrar prestamo de un libro
	public void registrarPrestamo(String autor, String nombreEstudiante) {
		Libro libro = arbol.buscar(autor);

		if (libro == null) {
			System.out.println("No se encontro el libro del autor: " + autor);
			return;
		}

		if (libro.isDisponible() == false) {
			System.out.println("ERROR: el libro ya esta prestado a " + libro.getPrestatario());
			return;
		}

		if (nombreEstudiante.equals("")) {
			System.out.println("ERROR: debe ingresar el nombre del estudiante");
			return;
		}

		libro.setDisponible(false);
		libro.setPrestatario(nombreEstudiante);
		System.out.println("Prestamo registrado correctamente!");
		System.out.println("El libro fue prestado a: " + nombreEstudiante);
	}

	// registrar devolucion
	public void registrarDevolucion(String autor) {
		Libro libro = arbol.buscar(autor);

		if (libro == null) {
			System.out.println("No se encontro el libro del autor: " + autor);
			return;
		}

		if (libro.isDisponible() == true) {
			System.out.println("ERROR: ese libro no esta prestado actualmente");
			return;
		}

		libro.setDisponible(true);
		libro.setPrestatario("");
		System.out.println("Devolucion registrada correctamente!");
	}

	// listar todos los libros en orden alfabetico
	public void listarTodosInOrden() {
		if (arbol.estaVacio()) {
			System.out.println("El catalogo esta vacio");
			return;
		}
		arbol.recorridoInOrden();
	}

	// listar en preorden
	public void listarPreOrden() {
		if (arbol.estaVacio()) {
			System.out.println("El catalogo esta vacio");
			return;
		}
		arbol.recorridoPreOrden();
	}

	// listar en postorden
	public void listarPostOrden() {
		if (arbol.estaVacio()) {
			System.out.println("El catalogo esta vacio");
			return;
		}
		arbol.recorridoPostOrden();
	}

	// listar solo los libros disponibles
	public void listarDisponibles() {
		System.out.println("=== LIBROS DISPONIBLES ===");
		Libro[] todos = arbol.getLibrosInOrden();
		int contador = 0;

		for (int i = 0; i < todos.length; i++) {
			if (todos[i].isDisponible() == true) {
				todos[i].mostrarInfo();
				contador++;
			}
		}

		if (contador == 0) {
			System.out.println("No hay libros disponibles en este momento");
		} else {
			System.out.println("Total disponibles: " + contador);
		}
	}

	// listar solo los libros prestados
	public void listarPrestados() {
		System.out.println("=== LIBROS PRESTADOS ===");
		Libro[] todos = arbol.getLibrosInOrden();
		int contador = 0;

		for (int i = 0; i < todos.length; i++) {
			if (todos[i].isDisponible() == false) {
				todos[i].mostrarInfo();
				contador++;
			}
		}

		if (contador == 0) {
			System.out.println("No hay libros prestados actualmente");
		} else {
			System.out.println("Total prestados: " + contador);
		}
	}

	// buscar por categoria
	public void buscarPorCategoria(String categoria) {
		if (categoria.equals("")) {
			System.out.println("ERROR: debe ingresar una categoria");
			return;
		}
		arbol.buscarPorCategoria(categoria);
	}

	// mostrar estadisticas del catalogo
	public void mostrarEstadisticas() {
		System.out.println("====== ESTADISTICAS DEL CATALOGO ======");
		System.out.println("Total de libros: " + arbol.contarNodos());
		System.out.println("Altura del arbol: " + arbol.altura());

		Libro primero = arbol.encontrarMinimo();
		Libro ultimo = arbol.encontrarMaximo();

		if (primero != null) {
			System.out.println("Primer autor (A-Z): " + primero.getAutor());
		}
		if (ultimo != null) {
			System.out.println("Ultimo autor (A-Z): " + ultimo.getAutor());
		}

		// contar disponibles y prestados
		Libro[] todos = arbol.getLibrosInOrden();
		int disponibles = 0;
		int prestados = 0;
		for (int i = 0; i < todos.length; i++) {
			if (todos[i].isDisponible() == true) {
				disponibles++;
			} else {
				prestados++;
			}
		}
		System.out.println("Libros disponibles: " + disponibles);
		System.out.println("Libros prestados: " + prestados);
		System.out.println("=======================================");
	}
}