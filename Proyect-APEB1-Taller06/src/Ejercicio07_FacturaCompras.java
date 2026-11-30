import java.util.Scanner;

/**
 * Ejercicio 07: Una empresa de comercialización de computadoras realiza el proceso de venta 
 * haciendo un descuento por tipo de cliente:
    Si es cliente tipo 1 hay un descuento del 10%
    Si es cliente tipo 2 hay un descuento del 20%
    En caso que sea otro tipo de cliente, no hay descuento.
* Generar un proceso que permita ingresar 7 ventas: por cada venta preguntar los siguiente datos:
    Nombre del cliente
    Costo de la computadora (solo se vende una computadora por transacción)
    Tipo de cliente
* Presentar el siguiente reporte:
* Cliente tipo 1, compra computadora con precio $100
 * @author Tamara Fernandez
 * @version 1.0
 */

public class Ejercicio07_FacturaCompras {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombreClient, reporte = "";
        double costoCompu, descTotal, precioFinal;
        int tipoClient, porcentDesc;
        
        System.out.println("Ingresar los siguientes datos: ");
        for (int cont = 1; cont <= 7; cont++) {
            System.out.println("    Cliente " + cont);
            System.out.print("Nombre del cliente: ");
            nombreClient = tcl.nextLine();
            System.out.print("Costo de la computadora: $");
            costoCompu = tcl.nextDouble();
            if (cont == 1)
                System.out.println("Guia para tipo de cliente:\n  1. Tipo 1: descuento del 10%\n  2. Tipo 2: descuento del 20%\n  3. Otro tipo: no hay descuento.");
            System.out.print("Tipo de cliente (1-3): ");
            tipoClient = tcl.nextInt();
            switch (tipoClient) {
                case 1:
                    porcentDesc = 10;
                    break;
                case 2:
                    porcentDesc = 20;
                    break;
                default:
                    porcentDesc = 0;
                    break;
            }
            descTotal = (porcentDesc / 100) * costoCompu;
            precioFinal = costoCompu - descTotal;
            
            reporte += nombreClient + ": Cliente tipo " + tipoClient + ", compra computadora con precio $" 
                    + costoCompu + ", con descuento del " + porcentDesc + "% ($" + descTotal + "). TOTAL: $" 
                    + precioFinal + "\n";
            
            tcl.nextLine();
        }
        
        System.out.printf("---------------------- Factura ----------------------\n%s", reporte);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Ingresar los siguientes datos: 
    Cliente 1
Nombre del cliente: Julian Castillo
Costo de la computadora: $250
Guia para tipo de cliente:
  1. Tipo 1: descuento del 10%
  2. Tipo 2: descuento del 20%
  3. Otro tipo: no hay descuento.
Tipo de cliente (1-3): 2
    Cliente 2
Nombre del cliente: Ana Gutierrez
Costo de la computadora: $1000
Tipo de cliente (1-3): 2
    Cliente 3
Nombre del cliente: Francisco Idrobo
Costo de la computadora: $550
Tipo de cliente (1-3): 3
    Cliente 4
Nombre del cliente: Alejandro Toro
Costo de la computadora: $100
Tipo de cliente (1-3): 1
    Cliente 5
Nombre del cliente: Victor Fuentes
Costo de la computadora: $850
Tipo de cliente (1-3): 3
    Cliente 6
Nombre del cliente: Patricio Sanchez
Costo de la computadora: $780
Tipo de cliente (1-3): 2
    Cliente 7
Nombre del cliente: Damian Alvarado
Costo de la computadora: $1000
Tipo de cliente (1-3): 1
---------------------- Factura ----------------------
Julian Castillo: Cliente tipo 2, compra computadora con precio $250.0, con descuento del 20% ($0.0). TOTAL: $250.0
Ana Gutierrez: Cliente tipo 2, compra computadora con precio $1000.0, con descuento del 20% ($0.0). TOTAL: $1000.0
Francisco Idrobo: Cliente tipo 3, compra computadora con precio $550.0, con descuento del 0% ($0.0). TOTAL: $550.0
Alejandro Toro: Cliente tipo 1, compra computadora con precio $100.0, con descuento del 10% ($0.0). TOTAL: $100.0
Victor Fuentes: Cliente tipo 3, compra computadora con precio $850.0, con descuento del 0% ($0.0). TOTAL: $850.0
Patricio Sanchez: Cliente tipo 2, compra computadora con precio $780.0, con descuento del 20% ($0.0). TOTAL: $780.0
Damian Alvarado: Cliente tipo 1, compra computadora con precio $1000.0, con descuento del 10% ($0.0). TOTAL: $1000.0
BUILD SUCCESSFUL (total time: 3 minutes 17 seconds)
 */