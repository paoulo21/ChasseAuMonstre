package main.sockets;
import java.io.*;
import java.net.*;
import java.util.*;

import main.java.Cell;
import main.java.Coordinate;

public class Receveur {
    private Socket clientSocket;
    private ObjectInputStream in;

    public Receveur(String serverAddress, int serverPort) {
        try {
            clientSocket = new Socket(serverAddress, serverPort);
            in = new ObjectInputStream(clientSocket.getInputStream());
            System.out.println("Connecté au serveur " + serverAddress + ":" + serverPort);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public TreeMap<Coordinate, Cell> receiveTreeMap() {
        try {
            return (TreeMap<Coordinate, Cell>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void close() {
        try {
            in.close();
            clientSocket.close();
            System.out.println("Connexion fermée.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        String serverAddress = "127.0.0.1";  
        int serverPort = 25000;            

        Receveur receiver = new Receveur(serverAddress, serverPort);

        TreeMap<Coordinate, Cell> receivedTreeMap = receiver.receiveTreeMap();
        if (receivedTreeMap != null) {
            System.out.println("TreeMap reçu : " + receivedTreeMap);
        }

        receiver.close();
    }
}
