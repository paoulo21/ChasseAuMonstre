package main.Sockets;

import java.io.*;
import java.net.*;
import java.util.*;

import fr.univlille.iutinfo.cam.player.perception.ICellEvent.CellInfo;
import main.java.Cell;
import main.java.CellEvent;
import main.java.Coordinate;

public class Server {
    private ServerSocket serverSocket;
    private Socket clientSocket;
    private ObjectOutputStream out;
    private ObjectInputStream in;

    public Server(int port) {
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("Le serveur est en écoute sur le port " + port);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void acceptConnection() {
        try {
            clientSocket = serverSocket.accept();
            out = new ObjectOutputStream(clientSocket.getOutputStream());
            in = new ObjectInputStream(clientSocket.getInputStream());
            System.out.println("Nouvelle connexion acceptée depuis " + clientSocket.getInetAddress());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void sendTreeMap(TreeMap<Coordinate, Cell> treeMap) {
        try {
            out.writeObject(treeMap);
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
            out.close();
            clientSocket.close();
            serverSocket.close();
            System.out.println("Connexions fermées.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        int port = 25000;
        Server server = new Server(port);
        server.acceptConnection();
    
        TreeMap<Coordinate, Cell> exampleTreeMap = new TreeMap<>();
        exampleTreeMap.put(new Coordinate(10), new Cell('e', new CellEvent(new Coordinate(10), CellInfo.EMPTY)));
        exampleTreeMap.put(new Coordinate(25), new Cell('s', new CellEvent(new Coordinate(25), CellInfo.MONSTER)));
    
        server.sendTreeMap(exampleTreeMap);
    
        TreeMap<Coordinate, Cell> receivedTreeMap = server.receiveTreeMap();
        if (receivedTreeMap != null) {
            System.out.println("TreeMap reçu : " + receivedTreeMap);
        }
    
        server.close();
    }
    
}
