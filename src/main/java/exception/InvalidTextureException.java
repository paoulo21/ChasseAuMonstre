package main.java.exception;

/**
 * <p>La classe de l'exception pour les textures.</p>
 * @see Exception
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class InvalidTextureException extends Exception{
    /**
     * <p>Le constructeur de la classe InvalidTextureException</p>
     * @see Exception
     */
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