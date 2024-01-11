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

    /**
     * Le constructeur de la classe Player. Il permet de créer un joueur avec un nom donnée.
     * @param name Le nom du joueur.
     * @see String
     */
    public Player(String name) {
        this.name = name;
    }

    /**
     * Le constructeur de la classe Player. Il permet de créer un joueur avec un nom donnée et des paramètres de jeu.
     * @param name Le nom du joueur.
     * @param sizeX La taille en X de la grille.
     * @param sizeY La taille en Y de la grille.
     * @param purcentWall Le pourcentage de mur dans la grille.
     * @param moreMove Si le joueur a plus de mouvement.
     * @param monsterBot Si le monstre est un bot.
     * @param hunterBot Si le chasseur est un bot.
     * @param level Le niveau de difficulté.
     * @param fog Le niveau de brouillard.
     * @param music Si la musique est activée.
     * @param volume Le volume de la musique.
     * @param mode Le mode de jeu.
     */
    public Player(String name, int sizeX, int sizeY, int purcentWall, boolean moreMove, boolean monsterBot, boolean hunterBot, String level, int fog, boolean music, double volume, String mode) {
        this(name);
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
     * @param newName Le nouveau nom du joueur.
     * @see Player#name
     */
    public void setName(String newName) {
        this.name = newName;
    }

    /**
     * @param name le nom à comparer
     * @return si le nom est déja pris
     */
    public boolean alreadyTake(String name) {
        return this.name.equals(name);
    }

    /**
     * Vérifie et modifie si le nom du joueur est le même que celui passé en paramètre.
     * @param name Le nom du joueur à vérifier.
     * @see Player#name
     * @see Player#alreadyTake(String)
     * @see Player#setName(String)
     * @return true si le nom du joueur est le même que celui passé en paramètre, il le renomme en ajoutant un compteur à la fin du nom. False si le nom du joueur est différent de celui passé en paramètre et le renome.
     */
    public boolean rename(String name) {
        int cpt = 2;
        if(alreadyTake(name)){
            this.setName(name +cpt);
            System.out.println("Le nom est déja pris, il a été changé en "+ this.name);
            cpt++;
            return true;
        }
        System.out.println("Le nom à été changé en "+ this.name);
        return false;
    }

    /**
     * Retourne le nom du joueur.
     * @return Le nom du joueur. {@link #getName()}
     */
    public String toString(){
        return this.name;
    }

    /**
     * Retourne si le joueur est un bot
     * @return la taille x de la grille
     */
    public int getSizeX() {
        return sizeX;
    }

    /**
     * Retourne la taille y de la grille
     * @return la taille y de la grille
     */
    public int getSizeY() {
        return sizeY;
    }

    /**
     * Retourne le pourcentage de mur
     * @return le pourcentage de mur
     */
    public int getPurcentWall() {
        return this.purcentWall;
    }

    /**
     * Retourne si le joueur a plus de mouvement
     * @return si le joueur a plus de mouvement
     */
    public boolean isMoreMove() {
        return moreMove;
    }

    /**
     * Retourne si le monstre est un bot
     * @return si le monstre est un bot
     */
    public boolean isMonsterBot() {
        return monsterBot;
    }

    /**
     * Retourne si le chasseur est un bot
     * @return si le chasseur est un bot
     */
    public boolean isHunterBot() {
        return hunterBot;
    }

    /**
     * Retourne le niveau de difficulté
     * @return le niveau de difficulté
     */
    public String getLevel() {
        return level;
    }

    /**
     * Retourne le niveau de brouillard
     * @return le niveau de brouillard
     */
    public int getFog() {
        return fog;
    }

    /**
     * Retourne si la musique est activée
     * @return si la musique est activée
     */
    public boolean isMusic() {
        return music;
    }

    /** 
     * Retourne le volume de la musique
     * @return le volume de la musique
     */
    public double getVolume() {
        return volume;
    }

    /**
     * Retourne le mode de jeu
     * @return le mode de jeu
     */
    public String getMode() {
        return mode;
    }

    /**
     * Modifie la taille x de la grille
     * @param sizeX la nouvelle taille x de la grille
     */
    public void setSizeX(int sizeX) {
        this.sizeX = sizeX;
    }

    /**
     * Modifie la taille y de la grille
     * @param sizeY la nouvelle taille y de la grille
     */
    public void setSizeY(int sizeY) {
        this.sizeY = sizeY;
    }

    /**
     * Modifie le pourcentage de mur
     * @param purcentWall le nouveau pourcentage de mur
     */
    public void setPurcentWall(int purcentWall) {
        this.purcentWall = purcentWall;
    }

    /**
     * Modifie si le joueur a plus de mouvement
     * @param moreMove si le joueur a plus de mouvement
     */
    public void setMoreMove(boolean moreMove) {
        this.moreMove = moreMove;
    }

    /**
     * Modifie si le monstre est un bot
     * @param monsterBot modifie si le monstre est un bot
     */
    public void setMonsterBot(boolean monsterBot) {
        this.monsterBot = monsterBot;
    }

    /**
     * Modifie si le chasseur est un bot
     * @param hunterBot modifie si le chasseur est un bot
     */
    public void setHunterBot(boolean hunterBot) {
        this.hunterBot = hunterBot;
    }

    /**
     * Modifie le niveau de difficulté
     * @param level le niveau de difficulté à modifier
     */
    public void setLevel(String level) {
        if(level.equals("easy") || level.equals("medium") || level.equals("hard")){
            this.level = level;
        } else {
            this.level = "easy";
        }
    }

    /**
     * Modifie le niveau de brouillard
     * @param fog le nouveau niveau de brouillard
     */
    public void setFog(int fog) {
        if (fog < 0) {
            fog = 0;
        } else if (fog > 5) {
            fog = 5;
        }
        this.fog = fog;
    }

    /**
     * Modifie si la musique est activée
     * @param music si la musique est activée
     */
    public void setMusic(boolean music) {
        this.music = music;
    }

    /**
     * Modifie le volume de la musique
     * @param volume le volume de la musique
     */
    public void setVolume(double volume) {
        if(volume < 0){
            volume = 0;
        } else if(volume > 100){
            volume = 100;
        }
        this.volume = volume;
    }

    /**
     * Modifie le mode de jeu
     * @param mode le mode de jeu
     */
    public void setMode(String mode) {
        this.mode = mode;
    }
}
