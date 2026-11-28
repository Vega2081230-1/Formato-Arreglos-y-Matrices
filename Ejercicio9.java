package com.mycompany.ejercicio9;
/**
 * @author Cristhian Geovanny Vega Novillo
 */
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int matriz[][] = new int[5][5];
        int mayor = 0, menor = 0;

        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print("Ingrese un numero: ");
                matriz[i][j] = entrada.nextInt();

                if (i == 0 && j == 0) {
                    mayor = matriz[i][j];
                    menor = matriz[i][j];
                }

                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                }

                if (matriz[i][j] < menor) {
                    menor = matriz[i][j];
                }
            }
        }

        System.out.println("Mayor valor: " + mayor);
        System.out.println("Menor valor: " + menor);
    }
}

