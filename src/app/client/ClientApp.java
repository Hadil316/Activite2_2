package app.client;

import app.model.CalculationRequest;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientApp {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("localhost", 1234);
        ObjectOutputStream oos = new ObjectOutputStream(socket.getOutputStream());
        ObjectInputStream ois = new ObjectInputStream(socket.getInputStream());
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("Entrez premier opérande ou exit :");
            String s1 = sc.nextLine();
            if (s1.equalsIgnoreCase("exit")) break;

            System.out.println("Entrez l'opérateur (+, -, *, /) :");
            String op = sc.nextLine();

            System.out.println("Entrez deuxième opérande :");
            String s2 = sc.nextLine();

            try {
                int op1 = Integer.parseInt(s1);
                int op2 = Integer.parseInt(s2);
                CalculationRequest operation = new CalculationRequest(op1, op, op2);

                oos.writeObject(operation);
                Object resultat = ois.readObject();
                System.out.println("Résultat reçu : " + resultat);
            } catch (NumberFormatException e) {
                System.out.println("Erreur : opérandes non valides");
            }
        }

        sc.close();
        ois.close();
        oos.close();
        socket.close();
    }
}

