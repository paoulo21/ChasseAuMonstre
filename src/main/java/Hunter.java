package main.java;

public class Hunter extends Player {
    
        public Hunter(String name) {
            super(name);
        }
    
        public Hunter() {
            super();
        }
    
        public String toString(){
            return this.getName() + " le chasseur ";
        }
    
}
