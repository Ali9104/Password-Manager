/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.passwordmanager;

import java.util.Scanner;

/**
 *
 * @author pc-le
 */
public class Main {
    public static void main(String[] args) throws Exception {

        Scanner scanner = new Scanner(System.in);

        // =============================
        // 1. DEMANDE DU MASTER PASSWORD
        // =============================
        System.out.print("Entrez votre mot de passe maître : ");
        String masterPassword = scanner.nextLine();

        // =============================
        // 2. CREATION DU PASSWORD MANAGER
        // =============================
        // 'passwords.json' = fichier où seront stockés les mots de passe
        PasswordManager pm = new PasswordManager(masterPassword, "passwords.json");

        boolean running = true;

        while (running) {

            // =============================
            // 3. AFFICHAGE DU MENU
            // =============================

            System.out.println("\n===== PASSWORD MANAGER =====");
            System.out.println("1. Ajouter un mot de passe");
            System.out.println("2. Afficher un mot de passe");
            System.out.println("3. Supprimer un mot de passe");
            System.out.println("4. Lister les comptes");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");

            String choice = scanner.nextLine();

            switch (choice) {

                // =============================
                // 4. AJOUT D'UN MOT DE PASSE
                // =============================
                case "1":
                    System.out.print("Nom du service (ex: gmail) : ");
                    String accountAdd = scanner.nextLine();

                    System.out.print("Mot de passe à enregistrer : ");
                    String passwordAdd = scanner.nextLine();

                    pm.addPassword(accountAdd, passwordAdd);
                    break;

                // =============================
                // 5. AFFICHER / DECHIFFRER
                // =============================
                case "2":
                    System.out.print("Nom du service : ");
                    String accountGet = scanner.nextLine();

                    String decrypted = pm.getPassword(accountGet);

                    if (decrypted != null) {
                        System.out.println("Mot de passe pour " + accountGet + " : " + decrypted);
                    }
                    break;

                // =============================
                // 6. SUPPRESSION D'UN MOT DE PASSE
                // =============================
                case "3":
                    System.out.print("Nom du service à supprimer : ");
                    String accountDelete = scanner.nextLine();

                    pm.deletePassword(accountDelete);
                    break;

                // =============================
                // 7. LISTE DES COMPTES
                // =============================
                case "4":
                    pm.listAccounts();
                    break;

                // =============================
                // 8. SORTIE DU PROGRAMME
                // =============================
                case "5":
                    running = false;
                    System.out.println("Fermeture du Password Manager...");
                    break;

                // =============================
                // 9. CHOIX INVALIDE
                // =============================
                default:
                    System.out.println("Choix invalide. Réessayez.");
            }
        }

        scanner.close();
    }
}
