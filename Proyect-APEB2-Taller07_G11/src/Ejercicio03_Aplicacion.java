import java.util.Arrays;
import java.util.Scanner;
/**
 * Ejercicio 03: "Texto del enunciado del ejercicio/problema...."
 *
 * @author Nicolás , Santiago
 * @version 1.0
 */

public class Ejercicio03_Aplicacion {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        //Sintaxis:
        //DECLARACION DEL ARREGLO  INICIALIZACION DEL ARREGLO
        //tipoArreglo nombArr [] = new tipoArreglo [cantidadValores];
        int cont = 1, lim;
        System.out.print("Deme el lim: ");
        lim = tcl.nextInt();
        String marcas[] = new String[lim];
        String marca;
        while (cont < lim) {
            while (true) {
                System.out.print("Deme marca: ");
                marca = tcl.next();
                if (marca.charAt(0) != 'A' && marca.charAt(0) != 'C'
                        && marca.charAt(0) != 't') {
                    break;
                }
            }
            marcas[cont] = marca;
            cont++;
        }
        System.out.println("MARCAS INGRESADAS: " + Arrays.toString(marcas));
    }
}

/**
 * *
 * Deme el lim: 3
Deme marca: Casa
Deme marca: Adidas
Deme marca: Silaa
Deme marca: Nike
MARCAS INGRESADAS: [null, Silaa, Nike]
BUILD SUCCESSFUL (total time: 26 seconds)
 */
