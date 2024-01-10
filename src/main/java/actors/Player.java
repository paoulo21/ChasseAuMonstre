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
    private int sizeX;
    private int sizeY;
    private int purcentWall;
    private boolean moreMove;
    private boolean monsterBot;
    private boolean hunterBot;
    private String level;
    private int fog;
    private boolean music;
    private double volume;
    private String mode;

    public Player(String name, int sizeX, int sizeY, int purcentWall, boolean moreMove, boolean monsterBot, boolean hunterBot, String level, int fog, boolean music, double volume, String mode) {
        this.name = name;
        this.sizeX = sizeX;
        this.sizeY = sizeY;
        this.purcentWall = purcentWall;
        this.moreMove = moreMove;
        this.monsterBot = monsterBot;
        this.hunterBot = hunterBot;
        this.level = level;
        this.fog = fog;
        this.music = music;
        this.volume = volume;
        this.mode = mode;
    }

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
        return this.name;
    }

    public int getSizeX() {
        return sizeX;
    }

    public int getSizeY() {
        return sizeY;
    }

    public int getPurcentWall() {
        return purcentWall;
    }

    public boolean isMoreMove() {
        return moreMove;
    }

    public boolean isMonsterBot() {
        return monsterBot;
    }

    public boolean isHunterBot() {
        return hunterBot;
    }

    public String getLevel() {
        return level;
    }

    public int getFog() {
        return fog;
    }

    public boolean isMusic() {
        return music;
    }

    public double getVolume() {
        return volume;
    }

    public String getMode() {
        return mode;
    }

    public void setSizeX(int sizeX) {
        this.sizeX = sizeX;
    }

    public void setSizeY(int sizeY) {
        this.sizeY = sizeY;
    }

    public void setPurcentWall(int purcentWall) {
        this.purcentWall = purcentWall;
    }

    public void setMoreMove(boolean moreMove) {
        this.moreMove = moreMove;
    }

    public void setMonsterBot(boolean monsterBot) {
        this.monsterBot = monsterBot;
    }

    public void setHunterBot(boolean hunterBot) {
        this.hunterBot = hunterBot;
    }

    public void setLevel(String level) {
        if(level.equals("easy") || level.equals("medium") || level.equals("hard")){
            this.level = level;
        } else {
            this.level = "easy";
        }
    }

    public void setFog(int fog) {
        if (fog < 0) {
            fog = 0;
        } else if (fog > 5) {
            fog = 5;
        }
        this.fog = fog;
    }

    public void setMusic(boolean music) {
        this.music = music;
    }

    public void setVolume(double volume) {
        if(volume < 0){
            volume = 0;
        } else if(volume > 100){
            volume = 100;
        }
        this.volume = volume;
    }

    public void setMode(String mode) {
        this.mode = mode;
    }
}
