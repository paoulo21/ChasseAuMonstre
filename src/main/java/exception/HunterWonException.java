package main.java.exception;

public class HunterWonException extends Exception{
    public HunterWonException(){
        super();
    } 
    public HunterWonException(String message){
        super(message);
    }
}