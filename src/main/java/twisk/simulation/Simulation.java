package twisk.simulation;

import twisk.monde.Etape;
import twisk.monde.Monde;
import twisk.outils.KitC;



/**
 * La classe Simulation simule le comportement des clients dans un monde défini par des étapes et des guichets.
 * Elle génère un environnement d'exécution C, compile les fichiers nécessaires, et utilise une bibliothèque partagée
 * pour exécuter la simulation.
 * Elle permet de simuler le parcours de clients dans un ensemble d'étapes, d'afficher l'état de la simulation à chaque
 * étape, et d'arrêter la simulation lorsque tous les clients ont atteint la sortie.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */
public class Simulation {
    /** KitC permettant la gestion de l'environnement de simulation en C. */
    private KitC kitC ;

    /** Nombre de clients dans la simulation. */
    private int nbClients ;

    public native int[] start_simulation(int nbEtapes, int nbGuichets, int nbClients, int[] tabJetons) ;
    public native int[] ou_sont_les_clients(int nbEtapes, int nbClients) ;
    public native void nettoyage();

    /**
     * Constructeur de la classe Simulation.
     * Initialisation avec un nombre par défaut de clients (6) et création de l'environnement pour la simulation en C.
     */
    public Simulation() {
        this.nbClients = 6 ; // Par defaut
        this.kitC = new KitC();
        this.kitC.creerEnvironnement();
    }


    /**
     * Retourne le nombre actuel de clients dans la simulation.
     * @return Le nombre de clients dans la simulation.
     */
    public int getNbClients() {
        return nbClients;
    }


    /**
     * Méthode qui lance la simulation du monde.
     * Elle génère le code C, compile les fichiers nécessaires, charge la bibliothèque partagée et simule
     * le déplacement des clients à travers les étapes du monde.
     * @param monde Le monde à simuler, qui contient les étapes et les guichets.
     */
    public void simuler(Monde monde){

        kitC.creerFichier(monde.toC());
        kitC.compiler();
        kitC.construireLaBibliotheque();
        System.out.println(monde); // affichage de la la composition du graphe du monde

        String osName = System.getProperty("os.name");
        String libraryExtension = osName.startsWith("Mac") ? ".dylib" : ".so";
        String libraryName = "/tmp/twisk/libTwisk" + libraryExtension;
        System.load(libraryName);

        // main.c
        int[] processusClients = this.start_simulation(monde.nbEtapes(), monde.nbGuichets(), getNbClients(), monde.getJetonsGuichets());

        System.out.print("Les clients : ");
        for (int i = 0; i < getNbClients(); i++) {
            System.out.print(processusClients[i] + (i < getNbClients() - 1 ? ", " : ""));
        }
        System.out.println("\n");

        boolean stop = false;
        while (!stop) {
            int[] positions = this.ou_sont_les_clients(monde.nbEtapes(), getNbClients());
            for (Etape etape : monde) {
                int numEtape = etape.getNumEtape();
                int nbClientActuel  = positions[numEtape * (getNbClients() + 1)];
                System.out.print("étape " + numEtape + " ("+ etape.getNom() + ") - " + nbClientActuel  + " client" + (nbClientActuel  > 1 ? "s : " : " : "));
                for (int i = 1; i <= nbClientActuel ; i++) {
                    System.out.print(positions[numEtape * (getNbClients() + 1) + i]);
                    if (i < nbClientActuel ) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
                if(numEtape == 1 && nbClientActuel  == getNbClients()){ // Condition d'arrêt : Tous les clients sont à l'étape 1 (sortie)
                    stop = true ;
                }
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        this.nettoyage();

    }

    /**
     * Modifie le nombre de clients dans la simulation.
     * @param i Le nouveau nombre de clients.
     */
    public void setNbClients(int i) {
        this.nbClients = i;
    }
}
