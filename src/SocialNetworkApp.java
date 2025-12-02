import java.util.List;
import java.util.Scanner;

public class SocialNetworkApp {
    private static SocialGraph graph = new SocialGraph();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        initializeSampleData();
        showMainMenu();
    }

    private static void initializeSampleData() {
        // Crear usuarios de ejemplo
        graph.addUser(new User(1, "Ana"));
        graph.addUser(new User(2, "Luis"));
        graph.addUser(new User(3, "Maria"));
        graph.addUser(new User(4, "Carlos"));
        graph.addUser(new User(5, "Elena"));
        graph.addUser(new User(6, "Pedro"));

        // Establecer amistades de ejemplo
        graph.addFriendship(1, 2);
        graph.addFriendship(1, 3);
        graph.addFriendship(2, 3);
        graph.addFriendship(2, 4);
        graph.addFriendship(3, 5);
        graph.addFriendship(4, 6);

        System.out.println("Datos de ejemplo cargados: 6 usuarios con amistades establecidas.");
    }

    private static void showMainMenu() {
        int opcion;

        do {
            System.out.println("\n=== RED SOCIAL - MENU PRINCIPAL ===");
            System.out.println("1. Agregar usuario");
            System.out.println("2. Eliminar usuario");
            System.out.println("3. Agregar amistad");
            System.out.println("4. Eliminar amistad");
            System.out.println("5. Recorrido BFS");
            System.out.println("6. Recorrido DFS");
            System.out.println("7. Camino mas corto entre usuarios");
            System.out.println("8. Amigos en comun");
            System.out.println("9. Sugerir amigos");
            System.out.println("10. Detectar comunidades");
            System.out.println("11. Usuario mas influyente");
            System.out.println("12. Mostrar todos los usuarios");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opcion: ");

            try {
                opcion = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Error: Ingrese un numero valido");
                opcion = -1;
                continue;
            }

            switch (opcion) {
                case 1: agregarUsuario(); break;
                case 2: eliminarUsuario(); break;
                case 3: agregarAmistad(); break;
                case 4: eliminarAmistad(); break;
                case 5: realizarBFS(); break;
                case 6: realizarDFS(); break;
                case 7: caminoMasCorto(); break;
                case 8: amigosEnComun(); break;
                case 9: sugerirAmigos(); break;
                case 10: detectarComunidades(); break;
                case 11: usuarioMasInfluyente(); break;
                case 12: mostrarUsuarios(); break;
                case 0: System.out.println("Saliendo del sistema..."); break;
                default: System.out.println("Opcion no valida");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void agregarUsuario() {
        System.out.print("Ingrese ID del nuevo usuario: ");
        int id = leerEntero();

        if (graph.userExists(id)) {
            System.out.println("Error: El ID ya existe");
            return;
        }

        System.out.print("Ingrese nombre del usuario: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("Error: El nombre no puede estar vacio");
            return;
        }

        graph.addUser(new User(id, nombre));
        System.out.println("Usuario agregado correctamente");
    }

    private static void eliminarUsuario() {
        System.out.print("Ingrese ID del usuario a eliminar: ");
        int id = leerEntero();

        if (!graph.userExists(id)) {
            System.out.println("Error: El usuario no existe");
            return;
        }

        graph.removeUser(id);
        System.out.println("Usuario eliminado correctamente");
    }

    private static void agregarAmistad() {
        System.out.print("Ingrese ID del primer usuario: ");
        int id1 = leerEntero();
        System.out.print("Ingrese ID del segundo usuario: ");
        int id2 = leerEntero();

        if (!graph.userExists(id1) || !graph.userExists(id2)) {
            System.out.println("Error: Uno o ambos usuarios no existen");
            return;
        }

        if (id1 == id2) {
            System.out.println("Error: No puede agregarse amistad consigo mismo");
            return;
        }

        graph.addFriendship(id1, id2);
        System.out.println("Amistad agregada correctamente");
    }

    private static void eliminarAmistad() {
        System.out.print("Ingrese ID del primer usuario: ");
        int id1 = leerEntero();
        System.out.print("Ingrese ID del segundo usuario: ");
        int id2 = leerEntero();

        if (!graph.userExists(id1) || !graph.userExists(id2)) {
            System.out.println("Error: Uno o ambos usuarios no existen");
            return;
        }

        graph.removeFriendship(id1, id2);
        System.out.println("Amistad eliminada correctamente");
    }

    private static void realizarBFS() {
        System.out.print("Ingrese ID del usuario para iniciar BFS: ");
        int id = leerEntero();

        if (!graph.userExists(id)) {
            System.out.println("Error: El usuario no existe");
            return;
        }

        System.out.println("Recorrido BFS:");
        graph.BFS(id);
    }

    private static void realizarDFS() {
        System.out.print("Ingrese ID del usuario para iniciar DFS: ");
        int id = leerEntero();

        if (!graph.userExists(id)) {
            System.out.println("Error: El usuario no existe");
            return;
        }

        System.out.println("Recorrido DFS:");
        graph.DFS(id);
    }

    private static void caminoMasCorto() {
        System.out.print("Ingrese ID del usuario origen: ");
        int id1 = leerEntero();
        System.out.print("Ingrese ID del usuario destino: ");
        int id2 = leerEntero();

        if (!graph.userExists(id1) || !graph.userExists(id2)) {
            System.out.println("Error: Uno o ambos usuarios no existen");
            return;
        }

        List<Integer> camino = graph.shortestPath(id1, id2);

        if (camino.isEmpty()) {
            System.out.println("No existe camino entre los usuarios");
        } else {
            System.out.println("Camino mas corto: " + camino);
            System.out.println("Distancia: " + (camino.size() - 1) + " conexiones");
        }
    }

    private static void amigosEnComun() {
        System.out.print("Ingrese ID del primer usuario: ");
        int id1 = leerEntero();
        System.out.print("Ingrese ID del segundo usuario: ");
        int id2 = leerEntero();

        if (!graph.userExists(id1) || !graph.userExists(id2)) {
            System.out.println("Error: Uno o ambos usuarios no existen");
            return;
        }

        List<User> amigosComunes = graph.findMutualFriends(id1, id2);

        if (amigosComunes.isEmpty()) {
            System.out.println("No hay amigos en comun");
        } else {
            System.out.println("Amigos en comun:");
            for (User amigo : amigosComunes) {
                System.out.println(" - " + amigo);
            }
        }
    }

    private static void sugerirAmigos() {
        System.out.print("Ingrese ID del usuario para sugerir amigos: ");
        int id = leerEntero();

        if (!graph.userExists(id)) {
            System.out.println("Error: El usuario no existe");
            return;
        }

        List<User> sugerencias = graph.suggestFriends(id);

        if (sugerencias.isEmpty()) {
            System.out.println("No hay sugerencias de amigos disponibles");
        } else {
            System.out.println("Sugerencias de amigos:");
            for (User sugerencia : sugerencias) {
                System.out.println(" - " + sugerencia);
            }
        }
    }

    private static void detectarComunidades() {
        List<List<User>> comunidades = graph.detectCommunities();

        System.out.println("Comunidades detectadas: " + comunidades.size());
        for (int i = 0; i < comunidades.size(); i++) {
            System.out.println("Comunidad " + (i + 1) + ": " + comunidades.get(i));
        }
    }

    private static void usuarioMasInfluyente() {
        User influyente = graph.mostInfluentialUser();

        if (influyente != null) {
            System.out.println("Usuario mas influyente: " + influyente);
        } else {
            System.out.println("No hay usuarios en la red");
        }
    }

    private static void mostrarUsuarios() {
        System.out.println("Usuarios en la red social:");
        for (User user : graph.getUsers().values()) {
            System.out.println(" - " + user + " | Amigos: " + user.getFriends().size());
        }
    }

    private static int leerEntero() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Error: Ingrese un numero valido: ");
            }
        }
    }
}