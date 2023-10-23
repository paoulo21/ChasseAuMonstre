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
        this.name = "Invité";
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
    public boolean alreadyTake(String name) {
        return this.name.equals(name);
    }

    /**
     * Returns a string representation of the player.
     * @return Le nom du joueur.
     */
    public String toString(){
        return this.name;
    }
}
