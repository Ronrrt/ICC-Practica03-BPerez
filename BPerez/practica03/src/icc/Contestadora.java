package icc;
/**
 * Programa para ejecutar el programa de simular de manera muy simple una contestadora de telefono.
 * @author Brandon Perez Hernandez
 * @version 1.0
 * @version de Java:OpenJDK 25.0.5.1
 */

import java.util.Scanner;

public class Contestadora {
    Mensaje[] mensaje;

    /**
    * Constructor por default, crea una contestadora con espacio para 10 mensajes.
    */
    public Contestadora () {
        this(10);
    }

    /**
    * Constructor de una contestadora con su capacidad respectiva especificada para la cantidad de mensajes.
    * @param capacidad - capacidad de la nueva contestadora.
    */
    public Contestadora (int capacidad) {
        mensaje = new Mensaje[capacidad];         

    }

    /**
    * Método para agregar un objeto mensaje a la contestadora en la primera casilla i que cumpla una de las siguientes
    * dos cosas: El mensaje almacenado en dicha casilla ya fue escuchado o El mensaje almacenado en dicha casilla es nulo.
    * @param mensaje - objecto mensaje a agregar en la contestadora.
    */
    public void agregarMensaje (Mensaje mensaje){
        int i;
        int contador = 0;
        for (i=0; i < this.mensaje.length && contador ==0 ; i++){
            if(this.mensaje[i] == null  || this.mensaje[i].fueEscuchado() == true ){
                  this.mensaje[i] = mensaje;
                  contador ++;
            }
            
        }

        if (contador == 0){
            System.out.println("La Contestadora está llena!");
            }
    }

    /**
    * Método para mostrar en pantalla el mensaje mas reciente que se tenga en la contestadora y no se haya escuchado.
    */
    public void escucharMensaje() {
        int i;
        int contador = 0;
        for (i=this.mensaje.length - 1; i >=0 && contador ==0 ; i--){

            if(!(this.mensaje[i] == null) && this.mensaje[i].fueEscuchado() == false ){
                System.out.println(mensaje[i].escuchar());
                contador ++;
                
            }
            
        }

        if (contador == 0){
            System.out.println("No hay mensajes sin escuchar!");
            }
    }

    /**
    * Método para mostrar en pantalla los mensajes no nulos de la contestadora y que no hayan sido escuchado.
    */
    public void escucharMensajes() {
        int i;
        int contador = 0;
        for (i=0; i < this.mensaje.length; i++){

            if(!(this.mensaje[i] == null) && this.mensaje[i].fueEscuchado() == false ){
                contador ++;
                System.out.println("Mensaje "+contador+ ": " + mensaje[i].escuchar());
                    
                
            }
            
        }

        if (contador != 0){
            System.out.println(contador + " mensaje(s) escuchados");

        }
        if (contador == 0){
            System.out.println("No hay mensajes");
        }
    }

    // ----------Menu-------

    static Contestadora contestadora = new Contestadora();
    static Scanner in = new Scanner(System.in);

    /* Método que muestra todas las opciones de un menú */
    private static void menu() {
        System.out.println("Contestadora\n");
        System.out.println("1. Agregar mensaje");
        System.out.println("2. Revisar mensaje reciente");
        System.out.println("3. Revisar mensajes");
        System.out.println("4. Salir");
        System.out.println("\nElige una opción");
    }

    /**
    * Método que realiza la opción elegida de un menú
    * @param opcion - opcion elegida.
    */
   
    private static void realizarAccion (int opcion) {
        switch (opcion) {
            case 1: // Agregar mensaje
                System.out.println("Introduce Mensaje ");
                String contenido = in.nextLine();
                Mensaje mensaje = new Mensaje (contenido);
                contestadora.agregarMensaje (mensaje);
                break;
            case 2:  //Revisar mensaje reciente
                contestadora.escucharMensaje();
                break;
            case 3:  // Revisar mensajes
                contestadora.escucharMensajes();      
                break;
            case 4: // Salir
                break;
            default:
                System.out.println("Opción incorrecta");
        }
    }

    public static void main(String[] pps) {
        int opcion;
        do {
            menu();                  // Muestra opciones
            opcion = in.nextInt();   // Lee opción elegida
            in.nextLine();
            realizarAccion(opcion);  // Ejecuta la opción elegida
        } while (opcion != 4);
    }


}