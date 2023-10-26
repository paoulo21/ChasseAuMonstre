package main.java;

/**
 * The Player class represents a player in a game.
 */
public class Player {
    /**
     * String name : The name of the player.
     */
    private String name;

    /**
     * Constructs a new player with the given name.
     * @param name The name of the player.
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Constructs a new player with the default name "Invité".
     */
    public Player() {
        this("Invité");
    }

    /**
     * Returns the name of the player.
     * @return The name of the player.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Sets the name of the player.
     * @param name The new name of the player.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Checks if the player has already taken a turn.
     * @param name The name of the player to check.
     * @return true if the player has already taken a turn, false otherwise.
     */
    public boolean rename(String name) {
        if(this.name.equals(name)){
            this.setName(name +'2');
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
     * 
     */
    public String toString(){
        return this.name;
    }
}
