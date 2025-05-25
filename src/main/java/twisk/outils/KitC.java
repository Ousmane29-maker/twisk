package twisk.outils;

import twisk.simulation.Client;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;

/**
 * La classe KitC gère la création de l'environnement nécessaire à la simulation en C, la génération du fichier source C,
 * la compilation du fichier source et la construction de la bibliothèque partagée.
 * Elle est responsable de :
 * 1. Créer un répertoire pour stocker les fichiers nécessaires à la simulation en C.
 * 2. Copier les fichiers nécessaires dans ce répertoire.
 * 3. Générer un fichier source C à partir du code fourni.
 * 4. Compiler le fichier source C.
 * 5. Créer une bibliothèque partagée à partir des fichiers compilés.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */

public class KitC {

    /**
     * Constructeur par défaut de la classe KitC.
     */
    public KitC() {

    }


    /**
     * Crée le répertoire nécessaire pour stocker les fichiers de la simulation et copie les fichiers
     * nécessaires dans ce répertoire sous /tmp/twisk.
     * Les fichiers "programmeC.o" et "def.h" sont copiés dans le répertoire créé, ainsi que le fichier
     * "codeNatif.o" depuis un emplacement spécifique.
     * Si le répertoire existe déjà, il ne sera pas recréé.
     */
    public void creerEnvironnement(){
        Path directory = Paths.get("/tmp/twisk");
        String osName = System.getProperty("os.name"); // Récupère le nom du système d'exploitation
        String bonDossier = osName.startsWith("Mac") ? "/codeC/Mac_OS/" : "/codeC/Linux/";
        try {
            // Création du répertoire twisk sous /tmp.
            Files.createDirectories(directory);

            // Copie des fichiers programmeC.o et def.h depuis les ressources dans le JAR
            String[] liste = {"programmeC.o", "def.h", "codeNatif.o"};
            for (String nom : liste) {
                InputStream src = getClass().getResourceAsStream(bonDossier + nom);
                Path dest = directory.resolve(nom);
                Files.copy(src, dest, StandardCopyOption.REPLACE_EXISTING);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    /**
     * Crée un fichier source C à partir du code fourni et le sauvegarde sous /tmp/twisk/client.c.
     * Le code C doit être fourni sous forme de chaîne de caractères.
     * @param codeC Le code C à écrire dans le fichier.
     */
    public void creerFichier(String codeC){
        BufferedWriter flotFiltre ;
        FileWriter flot ;
        try {
            flot = new FileWriter("/tmp/twisk/client.c") ;
            flotFiltre = new BufferedWriter(flot) ;
            flotFiltre.write(codeC) ;
            flotFiltre.close() ;
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    /**
     * Compile le fichier source C situé à /tmp/twisk/client.c en utilisant GCC.
     * La compilation crée un fichier objet client.o dans /tmp/twisk.
     */
    public void compiler(){
        ProcessBuilder pb = new ProcessBuilder("gcc", "-Wall", "-ansi", "-pedantic", "-fPIC", "-c", "/tmp/twisk/client.c", "-o", "/tmp/twisk/client.o");
        try {
            pb.inheritIO().start().waitFor();
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }

    }


    /**
     * Construit la bibliothèque partagée libTwisk.so à partir des fichiers objets générés.
     * La bibliothèque partagée est construite en utilisant les fichiers "programmeC.o", "codeNatif.o", et "client.o".
     * Le résultat est un fichier libTwisk.so situé dans le répertoire /tmp/twisk.
     */
    public void construireLaBibliotheque() {
        String osName = System.getProperty("os.name"); // le nom du OS
        String libraryExtension = osName.startsWith("Mac") ? ".dylib" : ".so"; // l'extension
        String libraryName = "/tmp/twisk/libTwisk" + libraryExtension;
        ProcessBuilder pb = new ProcessBuilder("gcc", "-shared", "/tmp/twisk/programmeC.o", "/tmp/twisk/codeNatif.o", "/tmp/twisk/client.o",
                "-o", libraryName);

        try {
            pb.inheritIO().start().waitFor();
        } catch (InterruptedException | IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * Méthode pour tuer les processus C. tue les PID.
     * @param p ArrayList de clients.
     */
    public void destructionC(ArrayList<Client> p){
        try{
            for(Client c : p) {
                ProcessBuilder process = new ProcessBuilder("kill", "-9", String.valueOf(c.getNumeroClient()));
                process.inheritIO().start().waitFor();
            }
        }catch (InterruptedException | IOException ex){
            ex.printStackTrace();
        }
    }


}
