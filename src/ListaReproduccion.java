public class ListaReproduccion {
    private Nodo cabeza;
    private Nodo cola;
    private int tamanio;
    private Nodo actual;

    public ListaReproduccion() {
        cabeza = null;
        cola = null;
        tamanio = 0;
        actual = null;
    }

    public boolean estaVacia() { return cabeza == null; }
    public int getTamanio() { return tamanio; }

    public void agregarAlInicio(Cancion c) {
        Nodo nuevo = new Nodo(c);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza = nuevo;
        }
        tamanio++;
        System.out.println("Agregada al inicio: " + c.getTitulo());
    }

    public void agregarAlFinal(Cancion c) {
        Nodo nuevo = new Nodo(c);
        if (estaVacia()) {
            cabeza = cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        tamanio++;
        System.out.println("Agregada al final: " + c.getTitulo());
    }

    public boolean insertarDespuesDe(int idReferencia, Cancion nueva) {
        Nodo aux = cabeza;
        while (aux != null && aux.cancion.getId() != idReferencia) {
            aux = aux.siguiente;
        }
        if (aux == null) {
            System.out.println("No se encontró la canción con ID " + idReferencia);
            return false;
        }
        Nodo nuevo = new Nodo(nueva);
        nuevo.siguiente = aux.siguiente;
        aux.siguiente = nuevo;
        if (aux == cola) cola = nuevo;
        tamanio++;
        System.out.println("Insertada después de ID " + idReferencia + ": " + nueva.getTitulo());
        return true;
    }

    public void buscarPorTitulo(String titulo) {
        Nodo aux = cabeza;
        int posicion = 1;
        boolean encontrado = false;
        while (aux != null) {
            if (aux.cancion.getTitulo().equalsIgnoreCase(titulo)) {
                System.out.println("Encontrada en posición " + posicion + ": " + aux.cancion);
                encontrado = true;
            }
            aux = aux.siguiente;
            posicion++;
        }
        if (!encontrado) System.out.println("No se encontró título: " + titulo);
    }

    public void buscarPorArtista(String artista) {
        Nodo aux = cabeza;
        int posicion = 1;
        boolean encontrado = false;
        while (aux != null) {
            if (aux.cancion.getArtista().equalsIgnoreCase(artista)) {
                System.out.println("Encontrada en posición " + posicion + ": " + aux.cancion);
                encontrado = true;
            }
            aux = aux.siguiente;
            posicion++;
        }
        if (!encontrado) System.out.println("No se encontró artista: " + artista);
    }

    public boolean eliminarPorId(int id) {
        if (estaVacia()) { System.out.println("Lista vacía."); return false; }
        if (cabeza.cancion.getId() == id) {
            System.out.println("Eliminada: " + cabeza.cancion.getTitulo());
            cabeza = cabeza.siguiente;
            if (cabeza == null) cola = null;
            tamanio--;
            return true;
        }
        Nodo aux = cabeza;
        while (aux.siguiente != null && aux.siguiente.cancion.getId() != id) {
            aux = aux.siguiente;
        }
        if (aux.siguiente == null) { System.out.println("No existe ID " + id); return false; }
        System.out.println("Eliminada: " + aux.siguiente.cancion.getTitulo());
        if (aux.siguiente == cola) cola = aux;
        aux.siguiente = aux.siguiente.siguiente;
        tamanio--;
        return true;
    }

    public boolean eliminarPorTitulo(String titulo) {
        if (estaVacia()) { System.out.println("Lista vacía."); return false; }
        if (cabeza.cancion.getTitulo().equalsIgnoreCase(titulo)) {
            System.out.println("Eliminada: " + cabeza.cancion.getTitulo());
            cabeza = cabeza.siguiente;
            if (cabeza == null) cola = null;
            tamanio--;
            return true;
        }
        Nodo aux = cabeza;
        while (aux.siguiente != null && !aux.siguiente.cancion.getTitulo().equalsIgnoreCase(titulo)) {
            aux = aux.siguiente;
        }
        if (aux.siguiente == null) { System.out.println("No existe título: " + titulo); return false; }
        System.out.println("Eliminada: " + aux.siguiente.cancion.getTitulo());
        if (aux.siguiente == cola) cola = aux;
        aux.siguiente = aux.siguiente.siguiente;
        tamanio--;
        return true;
    }

    public void mostrar() {
        if (estaVacia()) { System.out.println("Playlist vacía."); return; }
        Nodo aux = cabeza;
        int pos = 1;
        System.out.println("--- PLAYLIST (" + tamanio + " canciones) ---");
        while (aux != null) {
            System.out.println(pos + ". " + aux.cancion);
            aux = aux.siguiente;
            pos++;
        }
    }

    public void avanzarSiguiente() {
        if (estaVacia()) { System.out.println("No hay canciones."); return; }
        if (actual == null) actual = cabeza;
        else if (actual.siguiente != null) actual = actual.siguiente;
        else { System.out.println("Ya es la última canción. Regresando al inicio."); actual = cabeza; }
        System.out.println("Reproduciendo ahora: " + actual.cancion);
        System.out.println("Duración total acumulada: " + duracionTotal() + " segundos");
    }

    public int duracionTotal() {
        int total = 0;
        Nodo aux = cabeza;
        while (aux != null) { total += aux.cancion.getDuracionSegundos(); aux = aux.siguiente; }
        return total;
    }
}