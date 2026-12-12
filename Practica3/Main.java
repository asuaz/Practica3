package minheap;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        MinHeap heap = new MinHeap();
        Scanner scanner = new Scanner(System.in);
        menu(heap, scanner);
        scanner.close();
    }

    public static void menu(MinHeap heap, Scanner scanner) {
        boolean ejecutando = true;

        while (ejecutando) {
            System.out.println("\n==========================================");
            System.out.println("       MENÚ PRINCIPAL - MIN-HEAP");
            System.out.println("==========================================");
            System.out.println("1. Insertar elemento (insertar / upHeapify)");
            System.out.println("2. Eliminar y retornar mínimo (eliminarMin / downHeapify)");
            System.out.println("3. Consultar cima sin eliminar (peek)");
            System.out.println("4. Construir desde arreglo desordenado (heapify)");
            System.out.println("5. Mostrar contenido del montículo");
            System.out.println("6. Cargar datos de prueba rápidos");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");

            String entrada = scanner.nextLine().trim();
            int opcion;

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor ingrese un número del menú.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese la clave entera a insertar: ");
                    try {
                        int clave = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("Ingrese una descripción opcional (o presione Enter para omitir): ");
                        String desc = scanner.nextLine().trim();
                        heap.insertar(clave, desc);
                        System.out.println("Elemento insertado correctamente. Cima actual: " + heap.peek());
                    } catch (NumberFormatException e) {
                        System.out.println("Error: la clave debe ser un número entero válido.");
                    }
                    break;

                case 2:
                    Nodo eliminado = heap.eliminarMin();
                    if (eliminado == null) {
                        System.out.println("El montículo está vacío; no hay elemento mínimo que eliminar.");
                    } else {
                        System.out.println("Elemento mínimo eliminado: " + eliminado);
                        System.out.println("Nueva cima (peek): " + (heap.peek() != null ? heap.peek() : "vacío"));
                    }
                    break;

                case 3:
                    Nodo cima = heap.peek();
                    if (cima == null) {
                        System.out.println("El montículo está vacío.");
                    } else {
                        System.out.println("Elemento en la cima (mínimo): " + cima);
                    }
                    break;

                case 4:
                    System.out.print("Ingrese los números enteros separados por comas o espacios (ej. 40, 10, 30, 5, 10, 25): ");
                    String linea = scanner.nextLine().trim();
                    if (linea.isEmpty()) {
                        System.out.println("No se ingresaron valores.");
                        break;
                    }
                    String[] partes = linea.split("[,\\s]+");
                    int[] arreglo = new int[partes.length];
                    boolean errorParseo = false;

                    for (int i = 0; i < partes.length; i++) {
                        try {
                            arreglo[i] = Integer.parseInt(partes[i]);
                        } catch (NumberFormatException e) {
                            System.out.println("Valor no numérico detectado: '" + partes[i] + "'. Operación cancelada.");
                            errorParseo = true;
                            break;
                        }
                    }

                    if (!errorParseo) {
                        heap.heapify(arreglo);
                        System.out.println("Montículo reconstruido mediante heapify().");
                        heap.imprimirMonticulo();
                    }
                    break;

                case 5:
                    heap.imprimirMonticulo();
                    break;

                case 6:
                    int[] muestra = {45, 20, 35, 10, 20, 50, 5, 15};
                    heap.heapify(muestra);
                    System.out.println("Datos de prueba cargados y ordenados como Min-Heap:");
                    heap.imprimirMonticulo();
                    break;

                case 0:
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    ejecutando = false;
                    break;

                default:
                    System.out.println("Opción fuera de rango. Intente nuevamente.");
                    break;
            }
        }
    }
}