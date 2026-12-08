import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ABB abb = new ABB();
        int opcion = 0;

        do {
            System.out.println("\n=== PRACTICA DE ARBOLES BINARIOS DE BUSQUEDA (ABB) ===");
            System.out.println("1. Inicializar / Borrar Arbol");
            System.out.println("2. Mostrar Arbol");
            System.out.println("3. Buscar");
            System.out.println("4. Insertar");
            System.out.println("5. Eliminar");
            System.out.println("6. Modificar");
            System.out.println("7. Creditos");
            System.out.println("8. Salir");
            System.out.print("Elige una opcion: ");

            String entrada = sc.nextLine().trim();
            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                opcion = 0;
            }

            switch (opcion) {
                case 1:
                    abb.inicializar();
                    System.out.println("\nEl arbol ha sido inicializado / borrado correctamente.");
                    pausar(sc);
                    break;

                case 2:
                    if (abb.R == null) {
                        System.out.println("\nEl arbol esta vacio. No hay elementos para mostrar.");
                    } else {
                        System.out.println("\n--- Tipo de Recorrido ---");
                        System.out.println("1. PreOrder");
                        System.out.println("2. InOrder");
                        System.out.println("3. PostOrder");
                        System.out.print("Elige una opcion: ");
                        String subEntrada = sc.nextLine().trim();
                        int tipoRecorrido;
                        try {
                            tipoRecorrido = Integer.parseInt(subEntrada);
                        } catch (NumberFormatException e) {
                            tipoRecorrido = 0;
                        }

                        switch (tipoRecorrido) {
                            case 1:
                                System.out.print("\nRecorrido PreOrder: ");
                                abb.preOrder(abb.R);
                                System.out.println();
                                break;
                            case 2:
                                System.out.print("\nRecorrido InOrder: ");
                                abb.inOrder(abb.R);
                                System.out.println();
                                break;
                            case 3:
                                System.out.print("\nRecorrido PostOrder: ");
                                abb.postOrder(abb.R);
                                System.out.println();
                                break;
                            default:
                                System.out.println("\nOpcion de recorrido no valida.");
                                break;
                        }
                    }
                    pausar(sc);
                    break;

                case 3:
                    if (abb.R == null) {
                        System.out.println("\nEl arbol esta vacio.");
                    } else {
                        char buscarChar = leerCaracter(sc, "Ingresa el caracter a buscar: ");
                        int nivel = abb.buscarNivel(abb.R, buscarChar, 1);
                        if (nivel != -1) {
                            System.out.println("\nEl caracter '" + buscarChar + "' SI se encuentra en el arbol, en el nivel " + nivel + ".");
                        } else {
                            System.out.println("\nEl caracter '" + buscarChar + "' NO se encuentra en el arbol.");
                        }
                    }
                    pausar(sc);
                    break;

                case 4:
                    char insertarChar = leerCaracter(sc, "Ingresa el caracter a insertar: ");
                    abb.R = abb.insertar(abb.R, insertarChar);
                    System.out.println("\nCaracter '" + insertarChar + "' insertado correctamente.");
                    pausar(sc);
                    break;

                case 5:
                    if (abb.R == null) {
                        System.out.println("\nEl arbol esta vacio. No hay elementos para eliminar.");
                    } else {
                        char eliminarChar = leerCaracter(sc, "Ingresa el caracter a eliminar: ");
                        Nodo eliminado = abb.eliminar(abb.R, eliminarChar);
                        if (eliminado != null) {
                            System.out.println("\nCaracter '" + eliminarChar + "' eliminado correctamente.");
                        } else {
                            System.out.println("\nEl caracter '" + eliminarChar + "' no se encontro en el arbol. No se realizo la eliminacion.");
                        }
                    }
                    pausar(sc);
                    break;

                case 6:
                    if (abb.R == null) {
                        System.out.println("\nEl arbol esta vacio. No hay elementos para modificar.");
                    } else {
                        char modChar = leerCaracter(sc, "Ingresa el caracter a modificar: ");
                        Nodo eliminadoMod = abb.eliminar(abb.R, modChar);
                        if (eliminadoMod != null) {
                            char nuevoChar = leerCaracter(sc, "Ingresa el nuevo caracter: ");
                            abb.R = abb.insertar(abb.R, nuevoChar);
                            System.out.println("\nCaracter '" + modChar + "' modificado por '" + nuevoChar + "' correctamente.");
                        } else {
                            System.out.println("\nEl caracter '" + modChar + "' no se pudo localizar. No procede la modificacion.");
                        }
                    }
                    pausar(sc);
                    break;

                case 7:
                    System.out.println("\n--- CREDITOS ---");
                    System.out.println("Materia: Estructuras de Datos");
                    System.out.println("Nombre: Saul Abimael Ochoa Gonzalez");
                    System.out.println("Matricula: 25420046");
                    pausar(sc);
                    break;

                case 8:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nOpcion no valida. Intenta de nuevo.");
                    pausar(sc);
                    break;
            }
        } while (opcion != 8);

        sc.close();
    }

    private static char leerCaracter(Scanner sc, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine();
            if (!linea.isEmpty()) {
                return linea.charAt(0);
            }
            System.out.println("Debes ingresar al menos un caracter.");
        }
    }

    private static void pausar(Scanner sc) {
        System.out.print("\nPresiona Enter para volver al menu...");
        sc.nextLine();
    }
}
