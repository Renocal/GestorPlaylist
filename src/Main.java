import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ListaReproduccion lista = new ListaReproduccion();
        int opcion;

        // Casos de prueba
        lista.agregarAlFinal(new Cancion(1, "Espresso", "Sabrina Carpenter", 175));
        lista.agregarAlFinal(new Cancion(2, "Birds of a Feather", "Billie Eilish", 210));
        lista.agregarAlFinal(new Cancion(3, "Billie Jean", "Michael Jackson", 294));
        lista.agregarAlFinal(new Cancion(4, "Beat It", "Michael Jackson", 258));

        do {
            System.out.println("\n===== GESTOR DE PLAYLIST =====");
            System.out.println("1. Agregar al inicio (Reproducir siguiente)");
            System.out.println("2. Agregar al final (Agregar a la cola)");
            System.out.println("3. Insertar después de una canción (por ID)");
            System.out.println("4. Buscar por título");
            System.out.println("5. Buscar por artista");
            System.out.println("6. Eliminar por ID");
            System.out.println("7. Eliminar por título");
            System.out.println("8. Mostrar playlist");
            System.out.println("9. Avanzar a siguiente canción");
            System.out.println("0. Salir");
            System.out.print("Elige: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("ID: "); int id1 = sc.nextInt(); sc.nextLine();
                    System.out.print("Título: "); String t1 = sc.nextLine();
                    System.out.print("Artista: "); String a1 = sc.nextLine();
                    System.out.print("Duración seg: "); int d1 = sc.nextInt(); sc.nextLine();
                    lista.agregarAlInicio(new Cancion(id1, t1, a1, d1));
                    break;
                case 2:
                    System.out.print("ID: "); int id2 = sc.nextInt(); sc.nextLine();
                    System.out.print("Título: "); String t2 = sc.nextLine();
                    System.out.print("Artista: "); String a2 = sc.nextLine();
                    System.out.print("Duración seg: "); int d2 = sc.nextInt(); sc.nextLine();
                    lista.agregarAlFinal(new Cancion(id2, t2, a2, d2));
                    break;
                case 3:
                    System.out.print("ID de referencia: "); int ref = sc.nextInt(); sc.nextLine();
                    System.out.print("ID nueva: "); int id3 = sc.nextInt(); sc.nextLine();
                    System.out.print("Título: "); String t3 = sc.nextLine();
                    System.out.print("Artista: "); String a3 = sc.nextLine();
                    System.out.print("Duración seg: "); int d3 = sc.nextInt(); sc.nextLine();
                    lista.insertarDespuesDe(ref, new Cancion(id3, t3, a3, d3));
                    break;
                case 4:
                    System.out.print("Título a buscar: "); lista.buscarPorTitulo(sc.nextLine());
                    break;
                case 5:
                    System.out.print("Artista a buscar: "); lista.buscarPorArtista(sc.nextLine());
                    break;
                case 6:
                    System.out.print("ID a eliminar: "); lista.eliminarPorId(sc.nextInt()); sc.nextLine();
                    break;
                case 7:
                    System.out.print("Título a eliminar: "); lista.eliminarPorTitulo(sc.nextLine());
                    break;
                case 8: lista.mostrar(); break;
                case 9: lista.avanzarSiguiente(); break;
                case 0: System.out.println("Saliendo..."); break;
                default: System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}