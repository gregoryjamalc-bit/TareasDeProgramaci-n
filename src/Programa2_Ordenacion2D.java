/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
import java.util.Arrays;

public class Programa2_Ordenacion2D {
    public static void main(String[] args) {
     
        int[][] matriz = {
                {34, 12, 45},
                {67, 23, 89},
                {90, 11, 56}
        };

        int filaAOrdenar = 1; 

        System.out.println("Matriz original:");
        imprimirMatriz(matriz);

        ordenarFila(matriz, filaAOrdenar);

        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }

    public static void ordenarFila(int[][] matriz, int fila) {
        if (fila >= 0 && fila < matriz.length) {
            Arrays.sort(matriz[fila]); 
        } else {
            System.out.println("Fila no válida.");
        }
    }

    
    public static void imprimirMatriz(int[][] matriz) {
        for (int[] fila : matriz) {
            for (int valor : fila) {
                System.out.print(valor + "\t");
            }
            System.out.println();
        }
    }
}


