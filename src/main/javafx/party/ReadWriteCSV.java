package main.javafx.party;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.opencsv.CSVReader;
import com.opencsv.CSVWriter;
import com.opencsv.exceptions.CsvException;

import main.java.actors.Player;

public class ReadWriteCSV {
    private static final String PATH = "src/main/resources/login/Account.csv";

    public ReadWriteCSV(String[] args) throws CsvException {

        // Lire le fichier CSV
        List<String[]> lines = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(PATH))) {
            lines = reader.readAll();
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Modifier la ligne souhaitée (par exemple, la première ligne)
        if (!lines.isEmpty()) {
            String[] firstLine = lines.get(0);
            firstLine[0] = "NAME";
            firstLine[1] = "SIZEX";
            firstLine[2] = "SIZEY";
            firstLine[3] = "PURCENTWALL";
            firstLine[4] = "MOREMOVE";
            firstLine[5] = "MONSTERBOT";
            firstLine[6] = "HUNTERBOT";
            firstLine[7] = "LEVEL";
            firstLine[8] = "FOG";
            firstLine[9] = "MUSIC";
            firstLine[10] = "VOLUME";
            firstLine[11] = "MODE";
        }

        // Écrire les modifications dans le fichier CSV
        try (CSVWriter writer = new CSVWriter(new FileWriter(PATH))) {
            writer.writeAll(lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Permet d'importer les paramètres depuis un fichier CSV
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
                int purcentWall = 50;
                boolean moreMoves = false;
                boolean monsterBot = false;
                boolean hunterBot = false;
                String level = "hard";
                int fog = 0;
                boolean musicActivated = false;
                double volume = 0.5;
                String mode = "Default";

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
                    i++;
                }

                // Créez le joueur avec les paramètres extraits
                Player player = new Player(name);
                player.setSizeX(sizeX);
                player.setSizeY(sizeY);
                player.setPurcentWall(purcentWall);
                player.setMoreMove(moreMoves);
                player.setMonsterBot(monsterBot);
                player.setHunterBot(hunterBot);
                player.setLevel(level);
                player.setFog(fog);
                player.setMusic(musicActivated);
                player.setVolume(volume);
                player.setMode(mode);

                players.add(player);
            }
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        }
        return players;
    }

    /**
     * Permet d'exporter les paramètres dans un fichier CSV PAS FINI
     * @param players La liste des joueurs à exporter
     */
    public static void exportCSV(List<Player> players) {
        try {
            List<Player> existingPlayers = importCSV(); // Charger les joueurs existants

            // Mettre à jour les informations existantes avec les nouvelles informations
            for (Player updatedPlayer : players) {
                boolean playerUpdated = false;
                for (Player existingPlayer : existingPlayers) {
                    if (updatedPlayer.getName().equals(existingPlayer.getName())) {
                        existingPlayer.setSizeX(updatedPlayer.getSizeX());
                        existingPlayer.setSizeY(updatedPlayer.getSizeY());
                        existingPlayer.setPurcentWall(updatedPlayer.getPurcentWall());
                        existingPlayer.setMoreMove(updatedPlayer.isMoreMove());
                        existingPlayer.setMonsterBot(updatedPlayer.isMonsterBot());
                        existingPlayer.setHunterBot(updatedPlayer.isHunterBot());
                        existingPlayer.setLevel(updatedPlayer.getLevel());
                        existingPlayer.setFog(updatedPlayer.getFog());
                        existingPlayer.setMusic(updatedPlayer.isMusic());
                        existingPlayer.setVolume(updatedPlayer.getVolume());
                        existingPlayer.setMode(updatedPlayer.getMode());
                        // Mettez à jour d'autres informations du joueur si nécessaire
                        playerUpdated = true;
                        break; // Sortir de la boucle car le joueur a été mis à jour
                    }
                }

                // Si le joueur n'a pas été trouvé, ajouter la nouvelle ligne
                if (!playerUpdated) {
                    existingPlayers.add(updatedPlayer);
                }
            }

            // Réécrire l'ensemble du fichier avec les données mises à jour
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(PATH))) {
                bw.write("NAME;SIZEX;SIZEY;PURCENTWALL;MOREMOVE;MONSTERBOT;HUNTERBOT;LEVEL;FOG;MUSIC;VOLUME;MODE");
                bw.newLine();

                for (Player player : existingPlayers) {
                    bw.write(player.getName() + ";");
                    bw.write(player.getSizeX() + ";");
                    bw.write(player.getSizeY() + ";");
                    bw.write(player.getPurcentWall() + ";");
                    bw.write(player.isMoreMove() + ";");
                    bw.write(player.isMonsterBot() + ";");
                    bw.write(player.isHunterBot() + ";");
                    bw.write(player.getLevel() + ";");
                    bw.write(player.getFog() + ";");
                    bw.write(player.isMusic() + ";");
                    bw.write(player.getVolume() + ";");
                    bw.write(player.getMode() + ";");
                    bw.newLine(); // Ajouter une nouvelle ligne après chaque enregistrement
                }
            }
        } catch (Exception e) {
            System.err.println(e);
        }
    }


    public static void editCsv(String[] newLineCsv) {
        String filePath = PATH;

        List<String[]> lines = new ArrayList<>();
        try (CSVReader reader = new CSVReader(new FileReader(filePath))) {
            try {
                lines = reader.readAll();
            } catch (CsvException e) {
                e.printStackTrace();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (!lines.isEmpty()) {
            for (int i = 0; i < lines.size(); i++) {
               if (lines.get(i)[0].equals(newLineCsv[0])) {
                for (int j = 0; j < newLineCsv.length; j++) {
                    lines.get(i)[j] = newLineCsv[j];
                }
               }
            }
        }

        try (CSVWriter writer = new CSVWriter(new FileWriter(filePath))) {
            writer.writeAll(lines);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}
