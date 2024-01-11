package main.java.exception;

/**
 * <p>La classe qui gere l'exception liée au coordonée invalide.</p>
 * @see Exception
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class InvalidCoordinateException extends Exception{
    /**
     * Le constructeur de la classe InvalidCoordinateException
     * @see Exception
     */
    public InvalidCoordinateException(){
        super();
    } 
    /**
     * Le constructeur de la classe InvalidCoordinateException
     * @param message le message d'erreur
     * @see Exception
     */
    public InvalidCoordinateException(String message){
        super(message);
    }
}