package main.java.actors;

/**
 * <p>La classe qui initialise un joueur.</p>
 * La classe Player permet de créer un joueur avec un nom.
 * @author <a href="mailto:hocine.chebout.etu@univ-lille.fr">Hocine CHEBOUT</a>
 * @author <a href="mailto:manel.boumansour.etu@univ-lille.fr">Manel BOUMANSOUR</a>
 * @author <a href="mailto:illies.douhab.etu@univ-lille.fr">Illies DOUHAB</a>
 * @author <a href="mailto:paullouis.gomis.etu@univ-lille.fr">Paul-Louis GOMIS</a>
 */
public class Player {
    /**
     * String name : Le nom du joueur.
     * @see String
     */
    private String name;

    /**
     * Le constructeur de la classe Player. Il permet de créer un joueur avec un nom donnée.
     * @param name Le nom du joueur.
     * @see String
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Le constructeur par défaut de la classe Player. Il permet de créer un joueur avec un nom par défaut "Invité".
     * @see Player#name
     */
    public Player() {
        this("Invité");
    }

    /**
     * Accesseur du nom du joueur.
     * @return Le nom du joueur.
     * @see Player#name
     */
    public String getName() {
        return this.name;
    }

    /**
     * Mutateur du nom du joueur.
     * @param name Le nouveau nom du joueur.
     * @see Player#name
     * @return Le nouveau nom du joueur.
     */
    public void setName(String newName) {
        this.name = newName;
    }

    /**
     * Vérifie et modifie si le nom du joueur est le même que celui passé en paramètre.
     * @param name Le nom du joueur à vérifier.
     * @see Player#name
     * @see Player#setName(String)
     * @return true si le nom du joueur est le même que celui passé en paramètre, il le renomme en ajoutant un 2 à la fin du nom. False si le nom du joueur est différent de celui passé en paramètre.
     */
    public boolean rename(String name) {
        if(this.name.equals(name)){
            this.setName(name +"(2)");
            System.out.println("Le nom est déja pris, il a été changé en "+ this.name);
            return true;
        }
        System.out.println("Le nom n'existe pas, il reste "+ this.name);
        return false;
    }

    /**
     * @param name le nom à comparer
     * @return si le nom est déja pris
     */
    public boolean alreadyTake(String name) {
        return this.name.equals(name);
    }

    /**
     * Retourne le nom du joueur.
     * @return Le nom du joueur. {@link #getName()}
     */
    public String toString(){
        return this.getName();
    }
}
