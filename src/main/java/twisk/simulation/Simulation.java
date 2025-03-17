package twisk.simulation;

import twisk.monde.Etape;
import twisk.monde.Monde;
import twisk.outils.KitC;


public class Simulation {

    private static final int NB_ETAPES = 7;
    private static final int NB_GUICHETS = 2;
    private static final int NB_CLIENTS = 6;


    private KitC kitC ;

    private int nbClients ;
    public native int[] start_simulation(int nbEtapes, int nbGuichets, int nbClients, int[] tabJetons) ;
    public native int[] ou_sont_les_clients(int nbEtapes, int nbClients) ;
    public native void nettoyage();
    public Simulation() {
        this.nbClients = 6 ;
        this.kitC = new KitC();
        this.kitC.creerEnvironnement();
    }

    public int getNbClients() {
        return nbClients;
    }

    public void simuler(Monde monde){

        kitC.creerFichier(monde.toC());
        kitC.compiler();
        kitC.construireLaBibliotheque();
        System.out.println(monde.toString());
        System.out.println(monde.toC());
        System.load("/tmp/twisk/libTwisk.so");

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
                if(etape.getNumEtape() == 1 && nbClientActuel  == getNbClients()){ // Condition d'arrêt : Tous les clients sont à l'étape 1 (sortie)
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

    public void setNbClients(int i) {
        this.nbClients = i;
    }
}
