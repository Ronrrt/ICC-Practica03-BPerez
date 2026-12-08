package icc;
/**
 * Programa para simular de manera muy simple una contestadora de telefono.
 * @author Brandon Perez Hernandez
 * @version 1.0
 * @version de Java:OpenJDK 25.0.5.1
 */


public class Mensaje {
    private String contenido;
    private boolean escuchado;

    /**
    * Constructor de un mensaje a partir de el valor string llamado contenido
    * @param contenido - contenido del nuevo mensaje.
    */
    public Mensaje (String contenido){
        this.contenido = contenido;
        escuchado = false ;

    }

    /**
     * Constructor por omisión que crea un mensaje vacío.
     */
    public Mensaje() {
        this.contenido = "";
        this.escuchado = false;
    }

    /** Método para obtener el Contenido de el mensaje
    * @return String - el contendio del mensaje.
    */
    public String getContenido (){
        return this.contenido;
    }

    /** Método para obtener el estado de el valor booleano escuchado de el mensaje.
    * @return boolean - el estado de escuchado del mensaje.
    */
    public boolean getEscuchado (){
        return this.escuchado;
    }

    /**
    * Método para asignar contenido al nuevo mensaje.
    * @param contenido - nuevo valor para el mensaje.
    */
    public void setContenido (String contenido){
        this.contenido= contenido;
    }

    /**
    * Método para asignar el nuevo estado del valor escuchado al nuevo mensaje.
    * @param escuchado - nuevo valor para el mensaje
    */
    public void setEscuchado (boolean escuchado){
        this.escuchado= escuchado;

    }

    /**
    * Método para cambiar el estado del valor booleano escuchado a true
    * y obtener el contenido de el mensaje .
    * @return String - el contendio del mensaje.
    */
    public String escuchar(){
        escuchado = true ;
        return contenido;
    }

    /**
    * Método para verificcar que el valor de booleno de escuchado es true.
    * @return boolean - el estado de escuchado del mensaje.
    */
    public boolean fueEscuchado(){
        return escuchado == true;
    }

}