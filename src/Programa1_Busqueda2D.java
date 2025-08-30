/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Programa1_Busqueda2D {
    public static void main(String[] args) {
        int[][] matriz = {
                {10, 25, 37},
                {42, 15, 63},
                {78, 55, 91}
        };

        int valorBuscado = 15;
        int[] posicion = buscarValor(matriz, valorBuscado);

        if (posicion[0] == -1) {
            System.out.println("El valor " + valorBuscado + " no se encontró en la matriz.");
        } else {
            System.out.println("El valor " + valorBuscado +
                    " se encontró en la posición [fila=" + posicion[0] + ", columna=" + posicion[1] + "]");
        }
    }

    public static int[] buscarValor(int[][] matriz, int valor) {
        for (int fila = 0; fila < matriz.length; fila++) {
            for (int col = 0; col < matriz[fila].length; col++) {
                if (matriz[fila][col] == valor) {
                    return new int[]{fila, col};
                }
            }
        }
        return new int[]{-1, -1}; 
    }
}


