package main.java.exception;

public class MonsterWonException extends Exception{
    public MonsterWonException(){
        super();
    } 
    public MonsterWonException(String message){
        super(message);
    }
}