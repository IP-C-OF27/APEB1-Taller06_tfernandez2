import java.util.Scanner;

/**
 * Ejercicio 04: Realizar un programa Java que permita pedir por teclado el nombre de 5 empleados. Por cada empleado 
 * se debe solicitar el nombre, numero de días trabajados y costo del día trabajo. Calcular el valor a cancelar por 
 * la empresa para cada empleado. Presentar un reporte como el siguiente:

NOMBRE      NUMERO DE DÍAS TRABAJADOS	COSTO DEL DÍA	CANTIDAD A CANCELAR
Nombre 1	10                          $2.5            $25
Nombre 2	11                          $2              $22
Nombre 3	9                           $3              $27
Nombre 4	5                           $4              $20
Nombre 5	12                          $2              $24
 * @author Tamara Fernandez
 * @version 1.0
 */

public class Ejercicio04_NominaEmpresa {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int ;
        String tabla;
        
        System.out.println("------------- Nomina de la empresa -------------\nIngresar los siguientes datos: ");
        //System.out.println("Cant. de empleados: ");
        
        for (int contCiclo = 1; contCiclo <= 5; contCiclo++) {
            System.out.print("Nombre del empleado " + contCiclo + ": ");
            String nombre = tcl.nextLine();
            System.out.print("Numero de dias trabajados: ");
            int numDias = tcl.nextInt();
            System.out.print("Costo del dia: ");
            double costDia = tcl.nextDouble();
            double cantCancelar = 
        }
        
        System.out.printf("NOMBRE \tNUMERO DE DIAS TRABAJADOS \tCOSTO DEL DIA \tCANTIDAD A CANCELAR");
    }
}

/***
 * EVIDENCIA DEL RUN:
 * Pegue aquí la evidencia de la ejecución del .java
 */