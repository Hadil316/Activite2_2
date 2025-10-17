package app.server;

import app.model.CalculationRequest;

import java.io.*;
import java.net.*;

public class ServerApp {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(1234);
        System.out.println("Serveur en attente de connexion...");
        Socket socket = serverSocket.accept();
        System.out.println("Client connecté !");

        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());

        try {
            Object obj;
            while (true) {
                try {
                    obj = ois.readObject();
                    if (obj instanceof CalculationRequest) {
                        CalculationRequest op = (CalculationRequest) obj;
                        int result = 0;
                        switch (op.getOperator()) {
                            case "+":
                                result = op.getOp1() + op.getOp2();
                                break;
                            case "-":
                                result = op.getOp1() - op.getOp2();
                                break;
                            case "*":
                                result = op.getOp1() * op.getOp2();
                                break;
                            case "/":
                                if (op.getOp2() != 0) {
                                    result = op.getOp1() / op.getOp2();
                                } else {
                                    oos.writeObject("Erreur : division par zéro");
                                    continue;
                                }
                                break;
                            default:
                                oos.writeObject("Erreur : opérateur inconnu");
                                continue;
                        }
                        oos.writeObject(result);
                    } else {
                        oos.writeObject("Erreur : objet inconnu");
                    }
                } catch (EOFException e) {
                    System.out.println("Client a fermé la connexion.");
                    break;
                } catch (ClassNotFoundException e) {
                    System.out.println("Objet inconnu reçu !");
                }
            }
        } finally {
            ois.close();
            oos.close();
            socket.close();
            serverSocket.close();
            System.out.println("Serveur fermé.");
        }
    }
}

