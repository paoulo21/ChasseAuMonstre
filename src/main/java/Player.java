package main.java;

public class Player {
    private String name;

    public Player(String name) {
        this.name = name;
    }

    public Player() {
        this.name = "guest";
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString(){
        return this.name;
    }
    
}
