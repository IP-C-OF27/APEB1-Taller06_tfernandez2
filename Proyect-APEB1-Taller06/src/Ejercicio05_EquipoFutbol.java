import java.util.Scanner;

/**
 * Ejercicio 05: Generar una solución que permita ingresar jugadores de fútbol; por cada jugador se debe solicitar:
Nombre el jugador
Posición en el campo de juego
Edad
Estatura
* El ciclo de ingreso de información deberá terminar cuando el usuario lo decida. Se debe imprimir el siguiente 
* reporte (usar una cadena de acumulación):

Listado de Jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85
3. Moisés Caicedo -Mediocentro-, edad 19, estatura 1.88
4. Ángel Mena -Delantero-, edad 32, estatura 1.75
5. Michael Estrada -Delantero-, edad 27, estatura 1.93
Promedio de edades:  26.8
Promedio de estaturas: 1.87
 * @author Tamara Fernandez
 * @version 1.0
 */

public class Ejercicio05_EquipoFutbol {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int numJugador = 0, edad;
        double estatura, promEdad = 0, promEstatura = 0;
        String nombreJug, posicion, reporte = "", validContinuar;
        boolean continuar = true;
        
        System.out.println("Ingrese los datos requeridos.");
        
        while (continuar == true){
            numJugador++;
            System.out.println("Jugador " + numJugador);
            System.out.print("Nombre: ");
            nombreJug = tcl.nextLine();
            System.out.print("Posicion en el campo de juego: ");
            posicion = tcl.nextLine();
            System.out.print("Edad: ");
            edad = tcl.nextInt();
            System.out.print("Estatura (m): ");
            estatura = tcl.nextDouble();
            
            promEdad += edad;
            promEstatura += estatura;
            reporte += numJugador + ". " + nombreJug + " -" + posicion + "-, edad " + edad + ", estatura " 
                    + estatura + " m\n";
            
            System.out.println("Ingresar otro jugador? (S/N)");
            tcl.nextLine();
            validContinuar = tcl.nextLine();
            if ("N".equals(validContinuar) || "n".equals(validContinuar)) //NetBeans recomienda utilizar ".equals"; no se utiliza "==" para comparar String
                continuar = false;
        }
        promEdad /= numJugador;
        promEstatura /= numJugador;
        System.out.printf("\nListado de jugadores\n%s \nPromedio de edades: %.2f\nPromedio de estaturas: %.2f\n", 
                reporte, promEdad, promEstatura);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
Ingrese los datos requeridos.
Jugador 1
Nombre: Alexander Dominguez
Posicion en el campo de juego: Arquero
Edad: 32
Estatura (m): 1,95
Ingresar otro jugador? (S/N)
s
Jugador 2
Nombre: Xavier Arreaga
Posicion en el campo de juego: Defensa
Edad: 24
Estatura (m): 1,85
Ingresar otro jugador? (S/N)
S
Jugador 3
Nombre: Moises Caicedo
Posicion en el campo de juego: Mediocentro
Edad: 19
Estatura (m): 1,88
Ingresar otro jugador? (S/N)
S
Jugador 4
Nombre: Angel Mena
Posicion en el campo de juego: Delantero
Edad: 32
Estatura (m): 1,75
Ingresar otro jugador? (S/N)
s
Jugador 5
Nombre: Michael Estrada
Posicion en el campo de juego: Delantero
Edad: 27
Estatura (m): 1,93
Ingresar otro jugador? (S/N)
n

Listado de jugadores
1. Alexander Dominguez -Arquero-, edad 32, estatura 1.95 m
2. Xavier Arreaga -Defensa-, edad 24, estatura 1.85 m
3. Moises Caicedo -Mediocentro-, edad 19, estatura 1.88 m
4. Angel Mena -Delantero-, edad 32, estatura 1.75 m
5. Michael Estrada -Delantero-, edad 27, estatura 1.93 m
 
Promedio de edades: 26,80
Promedio de estaturas: 1,87
BUILD SUCCESSFUL (total time: 2 minutes 3 seconds)
 */