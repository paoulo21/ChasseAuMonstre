package main.java;
import java.util.Random;

public class Labyrinthe {

    private final int largeur;
    private final int hauteur;
    private final char[][] grille;

    public Labyrinthe(int largeur, int hauteur, int xEntree, int yEntree, int xSortie, int ySortie) {
        this.largeur = largeur;
        this.hauteur = hauteur;
        this.grille = new char[hauteur][largeur];
        initialiserGrille();
        genererLabyrinthe(xEntree, yEntree, xSortie, ySortie);
        grille[xEntree][yEntree] = 'E'; // Point d'entrée
        grille[xSortie][ySortie] = 'S'; // Point de sortie
    }

    private void initialiserGrille() {
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                grille[i][j] = '#'; // Mur
            }
        }
    }



    private void genererLabyrinthe(int xEntree, int yEntree, int xSortie, int ySortie) {
        grille[yEntree][xEntree] = ' '; // Point d'entrée
        grille[ySortie][xSortie] = ' '; // Point de sortie

        int[] directions = {0, 1, 2, 3}; // Nord, Est, Sud, Ouest
        melangerDirections(directions);

        for (int direction : directions) {
            int nx = xEntree + dx[direction] * 2;
            int ny = yEntree + dy[direction] * 2;

            if (estValide(nx, ny, xSortie, ySortie)) {
                grille[yEntree + dy[direction]][xEntree + dx[direction]] = ' '; // Mur
                genererLabyrinthe(nx, ny, xSortie, ySortie);
            }
        }
    }

    private void melangerDirections(int[] directions) {
        Random random = new Random();
        for (int i = directions.length - 1; i > 0; i--) {
            int index = random.nextInt(i + 1);
            int temp = directions[index];
            directions[index] = directions[i];
            directions[i] = temp;
        }
    }

    private boolean estValide(int x, int y, int xSortie, int ySortie) {
        return x > 0 && x < largeur - 1 && y > 0 && y < hauteur - 1 &&
               (x != xSortie || y != ySortie) && grille[y][x] == '#';
    }

    public void afficherLabyrinthe() {
        for (int i = 0; i < hauteur; i++) {
            for (int j = 0; j < largeur; j++) {
                System.out.print(grille[i][j]);
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int largeur = 21;
        int hauteur = 11;
        int xEntree = 1;
        int yEntree = 1;
        int xSortie = 19;
        int ySortie = 9;

        Labyrinthe labyrinthe = new Labyrinthe(largeur, hauteur, xEntree, yEntree, xSortie, ySortie);
        labyrinthe.afficherLabyrinthe();
    }

    // Directions : Nord, Est, Sud, Ouest
    private final int[] dx = {0, 1, 0, -1};
    private final int[] dy = {-1, 0, 1, 0};
}
