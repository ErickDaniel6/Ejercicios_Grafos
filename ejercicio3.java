package grafos;

public class ejercicio3 {

    public static void main(String[] args) {
        int numVertices = 7;
        Grafo grafo = new Grafo(numVertices);

        grafo.agregarArista(6, 0);
        grafo.agregarArista(6, 1);
        grafo.agregarArista(6, 2);
        grafo.agregarArista(6, 3);
        grafo.agregarArista(6, 4);
        grafo.agregarArista(0, 1);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(2, 3);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(4, 5);
        grafo.agregarArista(5, 0);
        grafo.agregarArista(5, 1);
        System.out.println("Ejercicio 3: 7 nodos, grado 5");
        System.out.println("Matriz de Adyacencia:");
        grafo.mostrarMatriz();
    }
}
