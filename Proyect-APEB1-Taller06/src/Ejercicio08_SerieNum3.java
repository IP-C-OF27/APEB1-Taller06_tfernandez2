/**
 * Ejercicio 08: Generar e imprimir la siguiente serie y su sumatoria:
    sumatoria = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
 * @author Tamara Fernandez
 * @version 1.0
 */

public class Ejercicio08_SerieNum3 {
    public static void main(String[] args) {
        int cont = 1;
        double sumatoria = 0, termino, denominador = 1;
        String serie = "";
        
        while (cont <= 10) {
            termino = 1 / denominador;
            if (denominador % 2 != 0){
                serie += "-(1/" + cont + ")";
                sumatoria -= termino;
            }
            else {
                serie += "+(1/" + cont + ")";
                sumatoria += termino;
            }
            
            denominador++;
            cont++;
        }
        System.out.println(sumatoria + " = " + serie);
    }
}

/***
 * EVIDENCIA DEL RUN:
 * run:
-0.6456349206349207 = -(1/1)+(1/2)-(1/3)+(1/4)-(1/5)+(1/6)-(1/7)+(1/8)-(1/9)+(1/10)
BUILD SUCCESSFUL (total time: 0 seconds)
 */