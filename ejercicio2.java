package grafos;

public class ejercicio2 {

    public static void main(String[] args) {
        int numVertices = 7;
        Grafo grafo = new Grafo(numVertices);

        grafo.agregarArista(3, 0);
        grafo.agregarArista(3, 1);
        grafo.agregarArista(3, 2);
        grafo.agregarArista(3, 4);
        grafo.agregarArista(3, 5);
        grafo.agregarArista(0, 1);
        grafo.agregarArista(2, 6);
        grafo.agregarArista(4, 6);
        grafo.agregarArista(5, 6);
        System.out.println("Ejercicio 2: 7 nodos, grado 5");
        System.out.println("Matriz de Adyacencia:");
        grafo.mostrarMatriz();
    }
}
