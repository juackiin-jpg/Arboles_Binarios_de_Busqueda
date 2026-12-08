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
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    abb.inicializar();
                    System.out.println("\nEl arbol ha sido inicializado / borrado correctamente");
                    break;

                case 2:
                    if (abb.R == null) {
                        System.out.println("\nEl arbol esta vacio. No hay elementos para mostrar");
                    } else {
                        System.out.println("\n--- Tipo de Recorrido ---");
                        System.out.println("1. PreOrder");
                        System.out.println("2. InOrder");
                        System.out.println("3. PostOrder");
                        System.out.print("Elige una opcion: ");
                        int tipoRecorrido = sc.nextInt();
                        sc.nextLine();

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
                    break;

                case 3:
                    if (abb.R == null) {
                        System.out.println("\nEl arbol esta vacio.");
                    } else {
                        System.out.print("Ingresa el caracter a buscar: ");
                        char buscarChar = sc.next().charAt(0);
                        sc.nextLine();
                        int nivel = abb.buscarNivel(abb.R, buscarChar, 1);
                        if (nivel != -1) {
                            System.out.println("\nEl caracter '" + buscarChar + "' SI se encuentra en el arbol, en el nivel " + nivel );
                        } else {
                            System.out.println("\nEl caracter '" + buscarChar + "' NO se encuentra en el arbol ");
                        }
                    }
                    break;

                case 4:
                    System.out.print("Ingresa el caracter a insertar: ");
                    char insertarChar = sc.next().charAt(0);
                    sc.nextLine();
                    abb.R = abb.insertar(abb.R, insertarChar);
                    System.out.println("\nCaracter '" + insertarChar + "' insertado correctamente.");
                    break;

                case 5:
                    if (abb.R == null) {
                        System.out.println("\nEl arbol esta vacio. No hay elementos para eliminar ");
                    } else {
                        System.out.print("Ingresa el caracter a eliminar: ");
                        char eliminarChar = sc.next().charAt(0);
                        sc.nextLine();
                        Nodo eliminado = abb.eliminar(abb.R, eliminarChar);
                        if (eliminado != null) {
                            System.out.println("\nCaracter '" + eliminarChar + "' eliminado correctamente ");
                        } else {
                            System.out.println("\nEl caracter '" + eliminarChar + "' no se encontro en el arbol. No se realizo la eliminacion");
                        }
                    }
                    break;

                case 6:
                    if (abb.R == null) {
                        System.out.println("\nEl arbol esta vacio. No hay elementos para modificar ");
                    } else {
                        System.out.print("Ingresa el caracter a modificar: ");
                        char modChar = sc.next().charAt(0);
                        sc.nextLine();
                        Nodo eliminadoMod = abb.eliminar(abb.R, modChar);
                        if (eliminadoMod != null) {
                            System.out.print("Ingresa el nuevo caracter: ");
                            char nuevoChar = sc.next().charAt(0);
                            sc.nextLine();
                            abb.R = abb.insertar(abb.R, nuevoChar);
                            System.out.println("\nCaracter '" + modChar + "' modificado por '" + nuevoChar + "' correctamente ");
                        } else {
                            System.out.println("\nEl caracter '" + modChar + "' no se pudo localizar. No procede la modificacion ");
                        }
                    }
                    break;

                case 7:
                    System.out.println("\n--- CREDITOS ---");
                    System.out.println("Materia: Estructuras de Datos");
                    System.out.println("Nombre: Saul Abimael Ochoa Gonzalez");
                    System.out.println("Matricula: 25420046");
                    System.out.println("Nombre: Sebastian Chavarria Gomez");
                    System.out.println("Matricula: 24170144");
                    System.out.println("Nombre: Abril Elizabeth Guillen Vargas");
                    System.out.println("Matricula: 25420166");

                    break;

                case 8:
                    System.out.println("\nSaliendo del programa...");
                    break;

                default:
                    System.out.println("\nOpcion no valida. Intenta de nuevo.");
                    break;
            }

            if (opcion != 8) {
                System.out.print("\nPresiona Enter para volver al menu");
                sc.nextLine();
            }
        } while (opcion != 8);

        sc.close();
    }
}
