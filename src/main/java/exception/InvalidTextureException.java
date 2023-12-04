package main.java.exception;

public class InvalidTextureException extends Exception{
    public InvalidTextureException(){
        super();
    } 
    public InvalidTextureException(String message){
        super(message);
    }
}