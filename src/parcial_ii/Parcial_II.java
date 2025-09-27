package parcial_ii;

import java.util.Scanner;

public class Parcial_II {

    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        int opc;

        do {
            System.out.println("---------- Calculadora de Matrices Segundo Parcial ----------");
            System.out.println("1. (2A) + (3B)");
            System.out.println("2. (A - B)");
            System.out.println("3. (4A) - (3B)");
            System.out.println("4. Salir");
            System.out.print("Elige una opcion: ");
            opc = lector.nextInt();

            switch (opc) {
                case 1:
                    PrimeraMatriz();
                    break;
                case 2:
                    SegundaMatriz();
                    break;
                case 3:
                    TerceraMatriz();
                    break;
                case 4:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opcion invalida");
            }

        } while (opc != 4);

    }

    
    public static void PrimeraMatriz() {
        Scanner lector = new Scanner(System.in);
        int[][] A = new int[3][2];
        int[][] B = new int[3][2];
        int[][] R = new int[3][2];
        int i, j;

        System.out.println("Ingrese los valores de la Matriz A :");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de la Matriz B :");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        System.out.println("El resultado de la matriz es:");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = (2 * A[i][j]) + (3 * B[i][j]);
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

   
    public static void SegundaMatriz() {
        Scanner lector = new Scanner(System.in);
        int[][] A = new int[3][2];
        int[][] B = new int[3][2];
        int[][] R = new int[3][2];
        int i, j;

        System.out.println("Ingrese los valores de la Matriz A :");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de la Matriz B :");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        System.out.println("El resultado de la matriz es:");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = A[i][j] - B[i][j];
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

    public static void TerceraMatriz() {
        Scanner lector = new Scanner(System.in);
        int[][] A = new int[3][2];
        int[][] B = new int[3][2];
        int[][] R = new int[3][2];
        int i, j;

        System.out.println("Ingrese los valores de la Matriz A :");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de la Matriz B :");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        System.out.println("El resultado de la matriz es:");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 2; j++) {
                R[i][j] = (4 * A[i][j]) - (3 * B[i][j]);
                System.out.print("|" + R[i][j] + "|");
            }
            System.out.println();
        }
    }

}
