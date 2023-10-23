package main.java;

public class Monster extends Player{

    public Monster(String name) {
        super(name);
    }

    public Monster() {
        super();
    }

    public String toString(){
        return this.getName() + " le monstre ";
    }
    
}
