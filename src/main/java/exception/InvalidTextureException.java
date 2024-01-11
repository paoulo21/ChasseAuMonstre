package main.java.exception;

public class InvalidTextureException extends Exception{
    public InvalidTextureException(){
        super();
    } 
    /**
     * <p>Le constructeur de la classe InvalidTextureException</p>
     * @param message le message d'erreur
     */
    public InvalidTextureException(String message){
        super(message);
    }
}