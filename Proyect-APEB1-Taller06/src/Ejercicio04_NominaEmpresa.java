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
        String tabla = "";
        
        System.out.println("------------- Nomina de la empresa -------------\nIngresar los siguientes datos: ");
        
        for (int contCiclo = 1; contCiclo <= 5; contCiclo++) {
            System.out.print("Nombre del empleado " + contCiclo + ": ");
            String nombreEmpl = tcl.nextLine();
            System.out.print("Numero de dias trabajados: ");
            int numDias = tcl.nextInt();
            System.out.print("Costo del dia: $");
            double costDia = tcl.nextDouble();
            double cantCancelar = costDia * numDias;
            
            //Una manera de utilizar variables String como si fueran printf (format a String) es utilizando String.format(), como se ve a continuación.
            tabla += String.format("%-20s %-30d $%-15.2f %-20.2f\n", nombreEmpl, numDias, costDia, cantCancelar); 
            //Los numeros indican el 'ancho de columna'.
            
            tcl.nextLine();
            System.out.print("\n");
        }
        
        System.out.println("---------------------------------------------------------------------------------------------");
        System.out.printf("%-20s %-30s %-15s %-20s\n", "NOMBRE", "NUMERO DE DIAS TRABAJADOS", "COSTO DEL DIA", "CANTIDAD A CANCELAR");
        System.out.printf("---------------------------------------------------------------------------------------------\n%s", tabla);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
------------- Nomina de la empresa -------------
Ingresar los siguientes datos: 
Nombre del empleado 1: Ricardo Gonzales
Numero de dias trabajados: 10
Costo del dia: $2,5

Nombre del empleado 2: Jose Tapia
Numero de dias trabajados: 11
Costo del dia: $2

Nombre del empleado 3: Estefania Bravo
Numero de dias trabajados: 9
Costo del dia: $3

Nombre del empleado 4: Timoteo Duque
Numero de dias trabajados: 5
Costo del dia: $4

Nombre del empleado 5: Damian Diaz
Numero de dias trabajados: 12
Costo del dia: $2

---------------------------------------------------------------------------------------------
NOMBRE               NUMERO DE DIAS TRABAJADOS      COSTO DEL DIA   CANTIDAD A CANCELAR 
---------------------------------------------------------------------------------------------
Ricardo Gonzales     10                             $2,50            25,00               
Jose Tapia           11                             $2,00            22,00               
Estefania Bravo      9                              $3,00            27,00               
Timoteo Duque        5                              $4,00            20,00               
Damian Diaz          12                             $2,00            24,00               
BUILD SUCCESSFUL (total time: 46 seconds)
 */