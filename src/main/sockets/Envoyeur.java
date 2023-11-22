package main.sockets;

import java.io.*;
import java.net.*;
import java.util.*;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.java.Cell;
import main.java.CellEvent;
import main.java.Coordinate;

public class Envoyeur {
    private Socket clientSocket;
    private ObjectOutputStream out;

    public Envoyeur(String serverAddress, int serverPort) {
        try {
            clientSocket = new Socket(serverAddress, serverPort);
            out = new ObjectOutputStream(clientSocket.getOutputStream());
            System.out.println("Connecté au serveur " + serverAddress + ":" + serverPort);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendTreeMap(TreeMap<Coordinate, Cell> treeMap) {
        try {
            out.writeObject(treeMap);
            System.out.println("TreeMap envoyé : " + treeMap);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void close() {
        try {
            out.close();
            clientSocket.close();
            System.out.println("Connexion fermée.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String serverAddress = "127.0.0.1";  // Adresse IP du serveur
        int serverPort = 25000;             // Port sur lequel le serveur écoute

        Envoyeur sender = new Envoyeur(serverAddress, serverPort);

        // Créez une TreeMap<Coordinate, Cell> à envoyer
        TreeMap<Coordinate, Cell> dataToSend = new TreeMap<>();
        dataToSend.put(new Coordinate(1, 2), new Cell('a', new CellEvent(new Coordinate(1, 2), CellInfo.EMPTY)));
        dataToSend.put(new Coordinate(3, 4), new Cell('b', new CellEvent(new Coordinate(3, 4), CellInfo.EMPTY)));

        sender.sendTreeMap(dataToSend);
        sender.close();
    }
}
