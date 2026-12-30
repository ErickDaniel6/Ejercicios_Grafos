package grafos;

import java.util.Scanner;

public class ejercicio5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ejercicio 5: vertices por teclado");
        System.out.print("Numero de vertices: ");
        int numVertices = sc.nextInt();
        Grafo grafo = new Grafo(numVertices);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);

        for (int i = 6; i < numVertices; i++) {
            grafo.agregarArista(i - 1, i);
        }

        System.out.println("Matriz de Adyacencia:");
        grafo.mostrarMatriz();
    }
}
