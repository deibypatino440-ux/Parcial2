// esta clase implementa el arbol binario de busqueda (BST)
// los libros se ordenan por el apellido del autor
public class ArbolBST {

	NodoBST raiz; // la raiz del arbol

	// constructor, el arbol empieza vacio
	public ArbolBST() {
		raiz = null;
	}

	// ---- INSERTAR ----
	// inserta un libro nuevo en el arbol segun el apellido del autor
	public void insertar(Libro libro) {
		// primero verifico que no exista ya ese autor
		if (buscar(libro.getAutor()) != null) {
			System.out.println("ERROR: ya existe un libro de ese autor en el catalogo");
			return;
		}
		raiz = insertarRecursivo(raiz, libro);
	}

	// metodo auxiliar recursivo para insertar
	public NodoBST insertarRecursivo(NodoBST nodo, Libro libro) {
		// caso base: si el nodo es null aqui va el libro nuevo
		if (nodo == null) {
			NodoBST nuevo = new NodoBST(libro);
			return nuevo;
		}

		// comparo el autor del libro con el autor del nodo actual
		String autorNuevo = libro.getAutor().toLowerCase();
		String autorActual = nodo.libro.getAutor().toLowerCase();

		if (autorNuevo.compareTo(autorActual) < 0) {
			// va a la izquierda porque va antes en el alfabeto
			nodo.izquierdo = insertarRecursivo(nodo.izquierdo, libro);
		} else if (autorNuevo.compareTo(autorActual) > 0) {
			// va a la derecha porque va despues en el alfabeto
			nodo.derecho = insertarRecursivo(nodo.derecho, libro);
		}

		return nodo;
	}

	// ---- BUSCAR ----
	// busca un libro por el nombre del autor
	public Libro buscar(String autor) {
		NodoBST resultado = buscarRecursivo(raiz, autor.toLowerCase());
		if (resultado == null) {
			return null;
		}
		return resultado.libro;
	}

	// metodo auxiliar para buscar
	public NodoBST buscarRecursivo(NodoBST nodo, String autor) {
		// si el nodo es null no encontre nada
		if (nodo == null) {
			return null;
		}

		String autorActual = nodo.libro.getAutor().toLowerCase();

		if (autor.equals(autorActual)) {
			// encontre el libro!
			return nodo;
		} else if (autor.compareTo(autorActual) < 0) {
			// busco a la izquierda
			return buscarRecursivo(nodo.izquierdo, autor);
		} else {
			// busco a la derecha
			return buscarRecursivo(nodo.derecho, autor);
		}
	}

 
	public boolean eliminar(String autor) {
		
		if (buscar(autor) == null) {
			System.out.println("ERROR: no existe un libro de ese autor");
			return false;
		}
		raiz = eliminarRecursivo(raiz, autor.toLowerCase());
		return true;
	}

	public NodoBST eliminarRecursivo(NodoBST nodo, String autor) {
		if (nodo == null) {
			return null;
		}

		String autorActual = nodo.libro.getAutor().toLowerCase();

		if (autor.compareTo(autorActual) < 0) {
			nodo.izquierdo = eliminarRecursivo(nodo.izquierdo, autor);
		} else if (autor.compareTo(autorActual) > 0) {
			nodo.derecho = eliminarRecursivo(nodo.derecho, autor);
		} else {
			
			if (nodo.izquierdo == null && nodo.derecho == null) {
				return null;
			}

			
			if (nodo.izquierdo == null) {
				return nodo.derecho;
			}
			if (nodo.derecho == null) {
				return nodo.izquierdo;
			}

			
			NodoBST sucesor = nodo.derecho;
			while (sucesor.izquierdo != null) {
				sucesor = sucesor.izquierdo;
			}
		
			nodo.libro = sucesor.libro;
			
			nodo.derecho = eliminarRecursivo(nodo.derecho, sucesor.libro.getAutor().toLowerCase());
		}

		return nodo;
	}


	public void recorridoInOrden() {
		System.out.println("Recorrido InOrden (orden alfabetico):");
		inOrden(raiz);
	}

	public void inOrden(NodoBST nodo) {
		if (nodo != null) {
			inOrden(nodo.izquierdo);
			nodo.libro.mostrarInfo();
			inOrden(nodo.derecho);
		}
	}

	// version que devuelve un arreglo con los libros en orden
	public Libro[] getLibrosInOrden() {
		int total = contarNodos();
		Libro[] libros = new Libro[total];
		int[] indice = {0}; // uso arreglo para poder modificarlo dentro del metodo
		llenarArregloInOrden(raiz, libros, indice);
		return libros;
	}

	public void llenarArregloInOrden(NodoBST nodo, Libro[] libros, int[] indice) {
		if (nodo != null) {
			llenarArregloInOrden(nodo.izquierdo, libros, indice);
			libros[indice[0]] = nodo.libro;
			indice[0]++;
			llenarArregloInOrden(nodo.derecho, libros, indice);
		}
	}

	// ---- RECORRIDO PREORDEN ----
	public void recorridoPreOrden() {
		System.out.println("Recorrido PreOrden:");
		preOrden(raiz);
	}

	public void preOrden(NodoBST nodo) {
		if (nodo != null) {
			nodo.libro.mostrarInfo();
			preOrden(nodo.izquierdo);
			preOrden(nodo.derecho);
		}
	}

	// ---- RECORRIDO POSTORDEN ----
	public void recorridoPostOrden() {
		System.out.println("Recorrido PostOrden:");
		postOrden(raiz);
	}

	public void postOrden(NodoBST nodo) {
		if (nodo != null) {
			postOrden(nodo.izquierdo);
			postOrden(nodo.derecho);
			nodo.libro.mostrarInfo();
		}
	}

	// ---- MINIMO ----
	// retorna el libro cuyo autor va primero en el alfabeto
	public Libro encontrarMinimo() {
		if (raiz == null) {
			System.out.println("El arbol esta vacio");
			return null;
		}
		NodoBST nodo = raiz;
		// el minimo siempre esta en el extremo izquierdo
		while (nodo.izquierdo != null) {
			nodo = nodo.izquierdo;
		}
		return nodo.libro;
	}

	// ---- MAXIMO ----
	// retorna el libro cuyo autor va ultimo en el alfabeto
	public Libro encontrarMaximo() {
		if (raiz == null) {
			System.out.println("El arbol esta vacio");
			return null;
		}
		NodoBST nodo = raiz;
		// el maximo siempre esta en el extremo derecho
		while (nodo.derecho != null) {
			nodo = nodo.derecho;
		}
		return nodo.libro;
	}

	// ---- CONTAR NODOS ----
	public int contarNodos() {
		return contarRecursivo(raiz);
	}

	public int contarRecursivo(NodoBST nodo) {
		if (nodo == null) {
			return 0;
		}
		// cuento el nodo actual + los nodos de la izquierda + los de la derecha
		int izq = contarRecursivo(nodo.izquierdo);
		int der = contarRecursivo(nodo.derecho);
		return 1 + izq + der;
	}

	// ---- ALTURA ----
	public int altura() {
		return alturaRecursiva(raiz);
	}

	public int alturaRecursiva(NodoBST nodo) {
		if (nodo == null) {
			return 0;
		}
		int alturaIzq = alturaRecursiva(nodo.izquierdo);
		int alturaDer = alturaRecursiva(nodo.derecho);

		// la altura es la mayor de los dos subarboles + 1
		if (alturaIzq > alturaDer) {
			return alturaIzq + 1;
		} else {
			return alturaDer + 1;
		}
	}

	// ---- BUSCAR POR ISBN ----
	// recorre todo el arbol buscando el isbn
	public Libro buscarPorIsbn(String isbn) {
		return buscarIsbnRecursivo(raiz, isbn);
	}

	public Libro buscarIsbnRecursivo(NodoBST nodo, String isbn) {
		if (nodo == null) {
			return null;
		}
		if (nodo.libro.getIsbn().equals(isbn)) {
			return nodo.libro;
		}
		// busco en el hijo izquierdo
		Libro encontrado = buscarIsbnRecursivo(nodo.izquierdo, isbn);
		if (encontrado != null) {
			return encontrado;
		}
		// busco en el hijo derecho
		encontrado = buscarIsbnRecursivo(nodo.derecho, isbn);
		return encontrado;
	}

	// ---- BUSCAR POR CATEGORIA ----
	public void buscarPorCategoria(String categoria) {
		System.out.println("Libros de la categoria: " + categoria);
		boolean encontre = buscarCategoriaRecursivo(raiz, categoria);
		if (encontre == false) {
			System.out.println("No se encontraron libros de esa categoria");
		}
	}

	public boolean buscarCategoriaRecursivo(NodoBST nodo, String categoria) {
		if (nodo == null) {
			return false;
		}
		boolean encontre = false;
		if (nodo.libro.getCategoria().toLowerCase().equals(categoria.toLowerCase())) {
			nodo.libro.mostrarInfo();
			encontre = true;
		}
		boolean izq = buscarCategoriaRecursivo(nodo.izquierdo, categoria);
		boolean der = buscarCategoriaRecursivo(nodo.derecho, categoria);

		if (izq == true || der == true) {
			encontre = true;
		}
		return encontre;
	}

	// verificar si el arbol esta vacio
	public boolean estaVacio() {
		if (raiz == null) {
			return true;
		}
		return false;
	}
}