
/**
 * Ejercicio 02: Escriba un programa que permita presentar la siguiente serie:
 * 1/2, 1/3, 2/5, 3/7, 5/11, 8/13, . . . fibonaccis / primos
 *
 * @author Santiago, Nicolás
 * @version 1.0
 */
public class Ejercicio02_SerieNum {

    public static void main(String[] args) {
        int a = 0, b = 1, fib, cantPrimos = 1, sec = 2, lim = 10;
        boolean esPrimo = true;
        fib = a + b;
        System.out.println("FIBO");
        while (cantPrimos <= lim) {
            for (int j = 2; j < sec; j++) {
                if (sec % j == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true) {
                fib = a + b;
                a = b;
                b = fib;
                System.out.print(fib + "/" + sec + ", ");
                cantPrimos++;
            }
            sec++;
            esPrimo = true;
        }
        System.out.println("");
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */
