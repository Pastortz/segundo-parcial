package parcial_ii;

import java.util.Scanner;

public class segundo_Ejercicio {

    public static void main(String[] args) {
        Scanner lector=new Scanner (System.in);
        int opcion;
        do {   
            System.out.println("---------Bienvenido a mi programa del segundo parcial---------- ");
            System.out.println("1. (5A)+(3B)");
            System.out.println("2. (A+B)");
            System.out.println("3. (2A)-(2B)");
            System.out.println("4. Salir");
            opcion=lector.nextInt();
            
            switch (opcion) {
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
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        } while (opcion!=4);
    }

    public static void  PrimeraMatriz() {
        Scanner lector = new Scanner (System.in);
        int [][] A =  new int [3][1];
        int [][] B = new int [3][1];
        int [][] R = new int [3][1];
        int i,j;
        
        System.out.println("Ingrese el valor de Matriz A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese el valor de Matriz B");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 B[i][j]=lector.nextInt();
            }
        }
        
        System.out.println("El resultado de la matriz es:");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 R[i][j]=(5*A[i][j])+(3*B[i][j]);
                 System.out.println("|"+R[i][j]+"|");
            }
        }
    }

    public static void  SegundaMatriz() {
        Scanner lector = new Scanner (System.in);
        int [][] A =  new int [3][1];
        int [][] B = new int [3][1];
        int [][] R = new int [3][1];
        int i,j;
        
        System.out.println("Ingrese el valor de Matriz A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese el valor de Matriz B");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 B[i][j]=lector.nextInt();
            }
        }
        
        System.out.println("El resultado de la matriz es:");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 R[i][j]=A[i][j]+B[i][j];
                 System.out.println("|"+R[i][j]+"|");
            }
        }
    }

    public static void  TerceraMatriz() {
        Scanner lector = new Scanner (System.in);
        int [][] A =  new int [3][1];
        int [][] B = new int [3][1];
        int [][] R = new int [3][1];
        int i,j;
        
        System.out.println("Ingrese el valor de Matriz A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese el valor de Matriz B");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 B[i][j]=lector.nextInt();
            }
        }
        
        System.out.println("El resultado de la matriz es:");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                 R[i][j]=(2*A[i][j])-(2*B[i][j]);
                 System.out.println("|"+R[i][j]+"|");
            }
        }
    }
}
