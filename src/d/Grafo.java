package d;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.LinkedList;


class Grafo {
    private List<Nodo> nodos;
    private int[][] matriz;
    private boolean dirigido;
    private boolean ponderado;

    public Grafo(boolean dirigido, boolean ponderado) {
        nodos = new ArrayList<>();
        matriz = new int[0][0];
        this.dirigido = dirigido;
        this.ponderado = ponderado;
    }

    public void AddNodo(Nodo nodo) {
        boolean existe = nodos.stream().anyMatch(n -> n.getData() == nodo.getData());

        if (existe) {
            System.out.println("Error: ya existe un vértice con el identificador '" + nodo.getData() + "'.");
            return;
        }
        nodos.add(nodo);
        int nuevoTam = nodos.size();
        int[][] nuevaMatriz = new int[nuevoTam][nuevoTam];

        // Copiar los valores anteriores
        for (int i = 0; i < nuevoTam - 1; i++) {
            for (int j = 0; j < nuevoTam - 1; j++) {
                nuevaMatriz[i][j] = matriz[i][j];
            }
        }

        matriz = nuevaMatriz; // Reemplaza la matriz anterior
    }

    public void AddArista(int src, int dst, int w) {
        if (!ponderado) w = 1;
        matriz[src][dst] = w;
        if (!dirigido) {
            matriz[dst][src] = w;
        }
    }
    public void AddArista(char src, char dst) {
        AddArista(src, dst, 1); // Llama al otro método con el peso por defecto
    }

    public void AddArista(char src, char dst, int w) {
        int i = obtenerIndice(src);
        int j = obtenerIndice(dst);
        if (i == -1 || j == -1) {
            System.out.println("Error: alguno de los vértices '" + src + "' o '" + dst + "' no existe.");
            return;
        }
        if (matriz[i][j] != 0) {
            System.out.println("Error: Ya hay un arista asignada");
            return;
        }
        matriz[i][j] = w;
        if (!dirigido)
            matriz[j][i] = w;
        System.out.println("Arista añadida");
    }

    public boolean CheckArista(int src, int dst) {
        return matriz[src][dst] != 0;
    }

    public void Print() {
        System.out.print("  ");
        for (Nodo node : nodos) {
            System.out.print(node.getData() + " ");
        }
        System.out.println();

        for (int i = 0; i < matriz.length; i++) {
            System.out.print(nodos.get(i).getData() + " ");
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }

    public void BFS(char start) {
        int s = obtenerIndice(start);
        if (s == -1) {
            System.out.println("Error: el vértice '" + start + "' no existe.");
            return;
        }
        boolean[] visitado = new boolean[nodos.size()];
        Queue<Integer> cola = new LinkedList<>();

        visitado[s] = true;
        cola.add(s);

        while (!cola.isEmpty()) {
            int actual = cola.poll();
            System.out.print(nodos.get(actual).getData() + " ");

            for (int i = 0; i < nodos.size(); i++) {
                if (matriz[actual][i] != 0 && !visitado[i]) {
                    visitado[i] = true;
                    cola.add(i);
                }
            }
        }
    }

    public void DFS(char start) {
        int s = obtenerIndice(start);
        if (s == -1) {
            System.out.println("Error: el vértice '" + start + "' no existe.");
            return;
        }
        boolean[] visitado = new boolean[nodos.size()];
        dfsRecursivo(s, visitado);
    }

    private void dfsRecursivo(int v, boolean[] visitado) {
        visitado[v] = true;
        System.out.print(nodos.get(v).getData() + " ");

        for (int i = 0; i < nodos.size(); i++) {
            if (matriz[v][i] != 0 && !visitado[i]) {
                dfsRecursivo(i, visitado);
            }
        }
    }

    public void EliminarArista(int src, int dst) {
        matriz[src][dst] = 0;
        if (!dirigido) matriz[dst][src] = 0;
    }

    public void EliminarArista(char src, char dst) {
        int i = obtenerIndice(src);
        int j = obtenerIndice(dst);
        if (i == -1 || j == -1) {
            System.out.println("Error: alguno de los vértices '" + src + "' o '" + dst + "' no existe.");
            return;
        }
        matriz[i][j] = 0;
        if (!dirigido) matriz[j][i] = 0;
        System.out.println("Arista eliminada");
    }

    public void RemoveNodo(char src) {
        int s = obtenerIndice(src);
        if (s == -1) {
            System.out.println("Índice inválido");
            return;
        }

        // Eliminar el nodo de la lista
        nodos.remove(s);
        
        int size = matriz.length;
        int[][] nuevaMatriz = new int[size - 1][size - 1];

        // Copiar todas las filas y columnas excepto la que se elimina
        int filaNueva = 0;
        for (int i = 0; i < size; i++) {
            if (i == s) continue; // saltar la fila eliminada
            int colNueva = 0;
            for (int j = 0; j < size; j++) {
                if (j == s) continue; // saltar la columna eliminada
                nuevaMatriz[filaNueva][colNueva] = matriz[i][j];
                colNueva++;
            }
            filaNueva++;
        }

        // Reemplazar la matriz antigua
        matriz = nuevaMatriz;
        System.out.println("Vertice eliminado");
    }

    private int obtenerIndice(char id) {
        for (int i = 0; i < nodos.size(); i++) {
            if (nodos.get(i).getData() == id) return i;
        }
        return -1;
    }

	

}
