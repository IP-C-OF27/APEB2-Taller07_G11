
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
        System.out.println("Fibonaccis / Primos: ");
        while (cantPrimos <= lim) {
            for (int i = 2; i < sec; i++) {
                if (sec % i == 0) {
                    esPrimo = false;
                    break;
                }
            }
            if (esPrimo == true) {
                System.out.print(fib + "/" + sec + ", ");
                fib = a + b;
                a = b;
                b = fib;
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
 * run:
 * Fibonaccis / Primos: 
1/2, 1/3, 2/5, 3/7, 5/11, 8/13, 13/17, 21/19, 34/23, 55/29, 
BUILD SUCCESSFUL (total time: 1 second)
 */
