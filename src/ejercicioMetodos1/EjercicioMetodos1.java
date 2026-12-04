package ejercicioMetodos1;

public class EjercicioMetodos1 {

    public static void main(String[] args) {
        /*
        Crea un método llamado mostrarBienvenida() que escriba por pantalla tres líneas con un mensaje de bienvenida a una aplicación. Desde main, invócalo dos veces.
public static void mostrarBienvenida()
Objetivo: Comprender static void y diferenciar definición de invocación.

         */

        //Se invoca dos veces como indica el metodo.
        mostrarBienvenida();
        mostrarBienvenida();

    }
    //Mensaje de Bienvenida con metodo void


    private static void mostrarBienvenida(){
        for(int i= 0; i<3; i++)
        System.out.println("Buenos dias");
    }
}
