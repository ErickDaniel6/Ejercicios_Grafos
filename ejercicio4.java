package grafos;

import java.util.Scanner;

public class ejercicio4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ejercicio 4: vertices y arcos por teclado");
        System.out.print("Numero de vertices: ");
        int numVertices = sc.nextInt();
        Grafo grafo = new Grafo(numVertices);

        grafo.agregarArista(0, 1);
        grafo.agregarArista(0, 2);
        grafo.agregarArista(0, 3);
        grafo.agregarArista(0, 4);
        grafo.agregarArista(0, 5);

        System.out.println("Ingrese mas arcos");
        while (true) {
            System.out.print("Origen: ");
            int origen = sc.nextInt();
            if (origen == -1) {
                break;
            }
            System.out.print("Destino: ");
            int destino = sc.nextInt();
            grafo.agregarArista(origen, destino);
        }

        System.out.println("Matriz de Adyacencia:");
        grafo.mostrarMatriz();
    }
}
