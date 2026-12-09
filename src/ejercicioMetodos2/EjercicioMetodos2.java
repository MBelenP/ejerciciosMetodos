package ejercicioMetodos2;

import java.sql.SQLOutput;

public class EjercicioMetodos2 {

    public static void main(String[] args) {

        /*
        Crea un método dibujarLinea() que muestre 30 guiones mediante un bucle for.
                   En main, muestra tres mensajes diferentes, separados por llamadas al método.
         */

        System.out.println("hola, buenos dias");
        dibujarLinea();
        System.out.println("hola, buenos dias dos");
        dibujarLinea();
        System.out.println("hola buenos dias tres");
        dibujarLinea();

    }
    private static void dibujarLinea(){
        for(int i = 0; i<30; i++){
            System.out.print("- ");
        }
        System.out.println();
    }
}
