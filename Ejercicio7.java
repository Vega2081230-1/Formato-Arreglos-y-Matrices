package com.mycompany.ejercicio7;
/**
 * @author Cristhian Geovanny Vega Novillo
 */
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        int matriz[][] = new int[4][4];
        int suma = 0;

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                System.out.print("Ingrese un numero: ");
                matriz[i][j] = entrada.nextInt();

                suma = suma + matriz[i][j];
            }
        }

        System.out.println("La suma total es: " + suma);
    }
}
