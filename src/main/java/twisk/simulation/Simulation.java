package twisk.simulation;

import twisk.monde.Etape;
import twisk.monde.Monde;
import twisk.outils.KitC;


public class Simulation {

    private static final int NB_ETAPES = 7;
    private static final int NB_GUICHETS = 2;
    private static final int NB_CLIENTS = 6;


    KitC kitC ;
    public native int[] start_simulation(int nbEtapes, int nbGuichets, int nbClients, int[] tabJetons) ;
    public native int[] ou_sont_les_clients(int nbEtapes, int nbClients) ;
    public native void nettoyage();
    public Simulation() {
        kitC = new KitC();
        kitC.creerEnvironnement();
    }
    public void simuler(Monde monde){

        kitC.creerFichier(monde.toC());
        kitC.compiler();
        kitC.construireLaBibliotheque();
        System.out.println(monde.toString());
        System.out.println(monde.toC());
        System.load("/tmp/twisk/libTwisk.so");

//        je sui pas sur si je dois utiliser les constants ou utiliser les methods
//        int[] processusClients = this.start_simulation(NB_ETAPES, NB_GUICHETS, NB_CLIENTS, monde.getJetonsGuichets());
        int[] processusClients = this.start_simulation(monde.nbEtapes(), monde.nbGuichets(), NB_CLIENTS, monde.getJetonsGuichets());

        System.out.print("Les clients : ");
        for (int i = 0; i < NB_CLIENTS; i++) {
            System.out.print(processusClients[i] + (i < NB_CLIENTS - 1 ? ", " : ""));
        }
        System.out.println("\n");

        boolean stop = false;
        while (!stop) {
            int[] positions = this.ou_sont_les_clients(monde.nbEtapes(), NB_CLIENTS);

            for (Etape etape : monde) {
                int nb_client_actuel = positions[etape.getNumEtape() * (NB_CLIENTS + 1)];
                System.out.print("étape " + etape.getNom() + " - " + nb_client_actuel + " client" + (nb_client_actuel > 1 ? "s : " : " : "));

                for (int i = 1; i <= nb_client_actuel; i++) {
                    System.out.print(positions[etape.getNumEtape() * (monde.nbEtapes() + 1) + i]);
                    if (i < nb_client_actuel) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
                if(etape.getNumEtape() == 1 && nb_client_actuel == NB_CLIENTS){ // conditon d'arrets la sortie a tjrs numEtape = 1
                    stop = true ;
                }
            }
//            for (int etape = 0; etape < monde.nbEtapes(); etape++) {
//                int nb_client_actuel = positions[etape * (NB_CLIENTS + 1)];
//                System.out.print("étape " + etape + " - " + nb_client_actuel + " client" + (nb_client_actuel > 1 ? "s : " : " : "));
//
//                for (int i = 1; i <= nb_client_actuel; i++) {
//                    System.out.print(positions[etape * (monde.nbEtapes() + 1) + i]);
//                    if (i < nb_client_actuel) {
//                        System.out.print(", ");
//                    }
//                }
//                System.out.println();
//                if(etape == 1 && nb_client_actuel == NB_CLIENTS){ // conditon d'arrets
//                    stop = true ;
//                }
//            }

            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        this.nettoyage();

    }

}
