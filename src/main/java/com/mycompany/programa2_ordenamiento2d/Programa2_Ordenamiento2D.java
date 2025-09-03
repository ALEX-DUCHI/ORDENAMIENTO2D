/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.programa2_ordenamiento2d;

/**
 *
 * @author User
 */
import java.util.Arrays;
public class Programa2_Ordenamiento2D {
public static void main(String[] args) {
        int[][] matriz = {
            {9, 2, 5},
            {1, 8, 4},
            {7, 3, 6}
        };
        System.out.println("Matriz original:");
        imprimirMatriz(matriz);
        int filaAOrdenar = 0;
        ordenarFila(matriz, filaAOrdenar);
        System.out.println("\nMatriz con la fila " + filaAOrdenar + " ordenada:");
        imprimirMatriz(matriz);
    }

    public static void ordenarFila(int[][] matriz, int fila) {
        if (fila < 0 || fila >= matriz.length) {
            System.out.println("Índice de fila inválido.");
            return;
        }
        Arrays.sort(matriz[fila]);
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}