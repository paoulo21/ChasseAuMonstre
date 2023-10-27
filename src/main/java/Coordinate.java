package main.java;

public class Coordinate {
    private int x;
    private int y;
    
    /**
     * Constructeur de la classe Coordinate
     * @param x
     * @param y
     */
    public Coordinate(int x, int y){
        this.x = x;
        this.y = y;
    }

    /**
     * Constructeur par défaut de la classe Coordinate (pas utilisé)
     */
    private Coordinate(){
        this(-1, -1);
    }

    /**
     * Constructeur de la classe Coordinate (pas utilisé)
     * @param xOrY
     */
    public Coordinate(int xOrY){
        this();
    }
    
    /**
     * @return
     */
    public int getX(){
        return this.x;
    }

    /**
     * @return
     */
    public int getY(){
        return this.y;
    }
    
    /**
     * @return
     */
    public String getXY(){
        return this.x +"/"+ this.y;
    }

    /**
     * @return
     */
    public boolean isValid(){
        return this.x >= 0 && this.y >= 0;
    }

    @Override
    public String toString() {
        return "Coordinate : " + this.getXY() + "\n" +"X = " + this.getX() + "\n" + "Y = " + this.getY();
    }
}