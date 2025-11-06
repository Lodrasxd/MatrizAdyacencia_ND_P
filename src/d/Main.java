package d;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Grafo grafo = new Grafo(false, true);
        Scanner scanner = new Scanner(System.in);
        System.out.println("Que operacion desea realizar?");
        boolean continueLoop = true;
        int option = 0;
        int peso;
        char sourceVertex, destinationVertex;

        while (continueLoop) {
            System.out.println("1.-Añadir vertice \n2.-Añadir arista\n3.-Eliminar arista\n4.-Eliminar vertice\n5.-Imprimir matriz de adyacencia\n6.-Realizar busqueda por amplitud (BFS)\n7.-Reealizar Busqueda en profundidad (DFS)\n8.-Salir");
            option = Integer.parseInt(scanner.nextLine());

            switch (option) {
                case 1:
                    System.out.println("con que caracter identificara al nuevo vertice?");
                    grafo.AddNodo(new Nodo(scanner.nextLine().charAt(0)));
                    System.out.println("\nVertice añadido");
                    scanner.nextLine();
                    System.out.flush();
                    break;
                case 2:
                    System.out.println("Escribe el caracter asignado del vertice origen");
                    sourceVertex = scanner.nextLine().charAt(0);
                    System.out.println("\nEscribe el caracter asignado del vertice destino");
                    destinationVertex = scanner.nextLine().charAt(0);
                    System.out.println("\nEscribe el peso a asignar al vertice");
                    peso = Integer.parseInt(scanner.nextLine());
                    grafo.AddArista(sourceVertex, destinationVertex,peso);
                    scanner.nextLine();
                    System.out.flush();
                    break;
                case 3:
                    System.out.println();
                    System.out.println("Escribe el caracter asignado del vertice origen");
                    sourceVertex = scanner.nextLine().charAt(0);
                    System.out.println("\nEscribe el caracter asignado del vertice destino");
                    destinationVertex = scanner.nextLine().charAt(0);
                    grafo.EliminarArista(sourceVertex, destinationVertex);
                    scanner.nextLine();
                    System.out.flush();
                    break;
                case 4:
                    System.out.println();
                    System.out.println("Escribe el caracter asignado del vertice a eliminar");
                    sourceVertex = scanner.nextLine().charAt(0);
                    grafo.RemoveNodo(sourceVertex);
                    
                    scanner.nextLine();
                    System.out.flush();
                    break;
                case 5:
                    System.out.println("Matriz de Adyacencia:\n");
                    grafo.Print();
                    scanner.nextLine();
                    System.out.flush();
                    break;
                case 6:
                    System.out.println("Escribe el caracter asignado del vertice de inicio");
                    grafo.BFS(scanner.nextLine().charAt(0));
                    scanner.nextLine();
                    System.out.flush();
                    break;
                case 7:
                    System.out.println("Escribe el caracter asignado del vertice de inicio");
                    grafo.DFS(scanner.nextLine().charAt(0));
                    scanner.nextLine();
                    System.out.flush();
                    break;
                case 8:
                    continueLoop = false;
                    System.out.println("Saliendo...");
                    scanner.nextLine();
                    break;
                default:
                    System.out.println("Opcion invalida");
                    scanner.nextLine();
                    break;
            }
        }
        scanner.close();
    }
}
