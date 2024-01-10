package main.javafx.party;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import main.java.actors.Player;

public class ReadWriteCSV {
    private static final String PATH = "src/main/resources/login/Account.csv";

    private ReadWriteCSV() {
    }

    /**
     * Permet d'importer les paramétres depuis un fichier CSV
     * @return La liste des joueurs importés
     */
    public static List<Player> importCSV() {
        String[] header;
        List<Player> players = new ArrayList<>();
        try (Scanner lineScanner = new Scanner(new File(PATH))) {
            header = lineScanner.nextLine().split(";");
            while (lineScanner.hasNextLine()) {
                Scanner fieldScanner = new Scanner(lineScanner.nextLine());
                fieldScanner.useDelimiter(";");
                String name ="";
                int sizeX = 10;
                int sizeY = 10;
                int purcentWall = 0;
                boolean moreMoves = false;
                boolean monsterBot = false;
                boolean hunterBot = false;
                String level = "hard";
                int fog = 0;
                boolean musicActivated = false;
                double volume = 0.5;
                String mode = "Default";
                // Ajoutez d'autres paramètres si besoins

                int i = 0;
                while (fieldScanner.hasNext()) {
                    if (header[i].equals("NAME")) {
                        name = fieldScanner.next();
                    } else if (header[i].equals("SIZEX")) {
                        sizeX = Integer.parseInt(fieldScanner.next());
                    } else if (header[i].equals("SIZEY")) {
                        sizeY = Integer.parseInt(fieldScanner.next());
                    } else if (header[i].equals("PURCENTWALL")) {
                        purcentWall = Integer.parseInt(fieldScanner.next());
                    } else if (header[i].equals("MOREMOVE")) {
                        moreMoves = Boolean.parseBoolean(fieldScanner.next());
                    }else if(header[i].equals("MONSTERBOT")){
                        monsterBot = Boolean.parseBoolean(fieldScanner.next());
                    }else if(header[i].equals("HUNTERBOT")){
                        hunterBot = Boolean.parseBoolean(fieldScanner.next());
                    }else if (header[i].equals("LEVEL")) {
                        level = fieldScanner.next();
                    } else if (header[i].equals("FOG")) {
                        fog = Integer.parseInt(fieldScanner.next());
                    }else if (header[i].equals("MUSIC")) {
                        musicActivated = Boolean.parseBoolean(fieldScanner.next());
                    } else if (header[i].equals("VOLUME")) {
                        volume = Double.parseDouble(fieldScanner.next());
                    } else if (header[i].equals("MODE")) {
                        mode = fieldScanner.next();
                    }
                    // Ajoutez d'autres conditions pour les paramètres supplémentaires
                    i++;
                }
                Player player = new Player(name);
                players.add(player);
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return players;
    }

    /**
     * @param fileName Le nom du fichier à créer
     * Permet d'exporter les paramétres dans un fichier CSV
     */
    public static void exportCSV() {
        try {
            FileWriter fileWriter = new FileWriter(PATH, true);
            try (BufferedWriter bw = new BufferedWriter(fileWriter)) {
                bw.newLine();
                for(int i = 0; i < importCSV().size(); i++){
                }
                bw.write(importCSV().get(0).getName() + ";");
            }
        } catch (Exception e) {
            System.err.println(e);
        }
    }
}
