import java.util.Arrays;
import java.util.Scanner;
/*
 * Ejercicio 03: Genera una aplicación que permita ingresar valores a un arreglo 
de cadenas. El arreglo almacena el número de elementos que el usuario lo 
disponga. Se puede plantear el escenario que se ingresen nombres de marcas de 
vehículos.

Por ejemplo, si el usuario decide ingresar 5 marcas; el arreglo solo debe 
permitir ingresar ese número de elementos.

Considerar las siguientes excepciones, no se contabilizan dentro del número 
de elementos, marcas que empiecen con las letras A, C, T.
 *
 * @author Nicolás , Santiago
 * @version 1.0
 */

public class Ejercicio03_Aplicacion {

    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int tamano = 0;
        String marca;
        System.out.print("Deme el tamano: ");
        tamano = tcl.nextInt();
        String marcas[] = new String[tamano];
        for (int i = 0; i < marcas.length; i++) {
            while(true){
                System.out.print("Deme la marca: ");
                marca = tcl.next();
                char ini = marca.charAt(0);
                if(ini != 'A' && ini != 'C' && ini != 'T')
                    break;
                else
                    System.out.println("Error marca");
            }
            marcas[i] = marca; 
        }
        System.out.println("INGRESOS EXITOSOS LAS MARC INGR SON:");
        System.out.println(Arrays.toString(marcas));
        /*for (String marca1 : marcas) {
            System.out.println(marca1);
        }*/
    }
}

/**
 * *
 run:
Deme el tamano: 3
Deme la marca: Toyota
Error marca
Deme la marca: Apple
Error marca
Deme la marca: Cassio
Error marca
Deme la marca: Mcdonald
Deme la marca: Samsung
Deme la marca: Kfc
INGRESOS EXITOSOS LAS MARC INGR SON:
Mcdonald
Samsung
Kfc
BUILD SUCCESSFUL (total time: 34 seconds)
 */
