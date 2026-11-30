import java.util.Scanner;

/**
 * Ejercicio 06: Generar un programa Java que permita ingresar 4 estudiantes; por cada uno de ellos ingresar el 
 * nombre del estudiante, el promedio de ciclo. Presentar el siguiente reporte
NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO
Estudiante 1            10          Aprobado
Estudiante 2            6.9         Reprobado
Estudiante 3            7           Aprobado
Estudiante 4            5           Reprobado
* Atención: con base al valor del promedio, usted debe asignar en cada registro el ESTADO de: Aprobado o Reprobado. 
* (Nota: se reprueba cuando la nota es menor a 7 pts.)
 * @author Tamara Fernandez
 * @version 1.0
 */

public class Ejercicio06_ReporteNotas {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String nombre, estado = "", reporte = "";
        int cont = 1;
        double promedio;
        
        do {            
            System.out.printf("Ingrese nombre del estudiante %d: ", cont);
            nombre = tcl.nextLine();
            System.out.print("Ingrese promedio del estudiante: ");
            promedio = tcl.nextDouble();
            if (promedio >= 0 && promedio <= 10){
                if (promedio < 7)
                    estado = "Reprobado";
                else
                    if (promedio >= 7)
                        estado = "Aprobado";
                reporte += nombre + "\t\t\t" + promedio + "\t\t\t" + estado + "\n";
            
                cont++;
            } else
                System.out.println("El valor introducido no es valido. Volver a ingresar.");
            
            tcl.nextLine();
        } while (cont <= 4);
        
        System.out.printf("\n\nNOMBRE DEL ESTUDIANTE\tPROMEDIO\tESTADO \n%s", reporte);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese nombre del estudiante 1: Julian Castillo
Ingrese promedio del estudiante: 10
Ingrese nombre del estudiante 2: Mateo Castillo
Ingrese promedio del estudiante: 69
El valor introducido no es valido. Volver a ingresar.
Ingrese nombre del estudiante 2: Mateo Castillo
Ingrese promedio del estudiante: 6,9
Ingrese nombre del estudiante 3: Ariana Paredes
Ingrese promedio del estudiante: 7
Ingrese nombre del estudiante 4: Helena Rojas
Ingrese promedio del estudiante: 5


NOMBRE DEL ESTUDIANTE	PROMEDIO	ESTADO 
Julian Castillo			10.0			Aprobado
Mateo Castillo			6.9			Reprobado
Ariana Paredes			7.0			Aprobado
Helena Rojas			5.0			Reprobado
BUILD SUCCESSFUL (total time: 1 minute 32 seconds)
 */