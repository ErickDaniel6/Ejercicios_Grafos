package grafos;

public class ejercicio1 {

    public static void main(String[] args) {
        int numVertices = 7;
        Grafo grafo = new Grafo(numVertices);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);
        grafo.agregarArista(1, 2);
        grafo.agregarArista(2, 3);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(4, 5);
        grafo.agregarArista(5, 6);
        System.out.println("Ejercicio 1: 7 nodos, grado 5");
        System.out.println("Matriz de Adyacencia:");
        grafo.mostrarMatriz();
    }
}
