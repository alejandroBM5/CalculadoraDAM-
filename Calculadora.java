
package ejerciciosdam;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Introduzca el primer numero:");
        int n1 = teclado.nextInt();
        System.out.println("Introduzca el segundo numero:");
        int n2 = teclado.nextInt();
        
        suma (n1, n2);
        resta(n1,n2);
        multiplicacion(n1,n2);

        system.out.println("Bienvenido a la calculadora");
        System.out.println("Calculadora de Alejandro");
    }
    static int suma(int a, int b){
        int resultado = a + b;
        return resultado;
    }
    static int resta (int a, int b){
        int resultado = a - b;
        return resultado;
    }
    static int multiplicacion (int a, int b){
        int resultado = a * b;
        return resultado;
    }
}
