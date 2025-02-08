package twisk;

import twisk.monde.*;
import twisk.simulation.Simulation;

public class ClientTwisk {

    public static void main(String[] args){
        System.out.println(("---TOBOGAN---"));
        testMonde1();
        System.out.println(("\n---HOPITAL--- "));
        testMonde2();
    }

    private static void testMonde2() {

        Monde monde = new Monde();
        Etape accueil = new Guichet("Accueil administratif", 10);
        Etape salle_attente = new ActiviteRestreinte("Salle d'attente", 12,4);
        Etape consultation = new Activite("Consultation avec un médecin", 7,2);
        Etape secretariat = new Guichet("Passage au secrétariat médical", 6);
        Etape prise_de_sang = new Activite("Prise de sang",12,5);
        Etape radiographie = new Activite("Radiographie", 15,2);
        Etape attente_resultats = new Activite("Salle d'attente des résultats", 8,2);
        Etape diagnostic = new Activite("Diagnostic et explication au patient", 11,5);
        Etape pharmacie = new Guichet("Pharmacie", 5);
        Etape paiement = new ActiviteRestreinte( "Facturation et paiement", 5,2);
        Etape sortie_sans_cons = new ActiviteRestreinte("Sortie sans consultation");

        monde.ajouter(accueil,salle_attente,consultation,secretariat,prise_de_sang,radiographie,
                attente_resultats,diagnostic,pharmacie,paiement,sortie_sans_cons);

        monde.aCommeEntree(accueil, salle_attente);
        monde.aCommeSortie(paiement, sortie_sans_cons);

        accueil.ajouterSuccesseur(salle_attente);
        salle_attente.ajouterSuccesseur(consultation, secretariat);
        secretariat.ajouterSuccesseur(sortie_sans_cons);
        consultation.ajouterSuccesseur(prise_de_sang, radiographie, pharmacie);
        prise_de_sang.ajouterSuccesseur(attente_resultats);
        radiographie.ajouterSuccesseur(attente_resultats);
        attente_resultats.ajouterSuccesseur(diagnostic);
        diagnostic.ajouterSuccesseur(pharmacie);
        pharmacie.ajouterSuccesseur(paiement);

        Simulation simulation = new Simulation();
        simulation.simuler(monde);

//        Accueil administratif (Guichet) →
//        Salle d'attente (Activité) →
//        Consultation avec un médecin (Activité) →
//        Passage au secrétariat médical pour examens (Guichet) →
//        Prise de sang au laboratoire (Activité) →
//        Radiographie (Activité) →
//        Salle d'attente des résultats (Activité) →
//        Analyse des résultats par un médecin (Activité) →
//        Diagnostic et explication au patient (Activité) →
//        Pharmacie de l'hôpital pour médicaments (Guichet) →
//        Traitement ou soins infirmiers (Activité) →
//        Facturation et paiement (Guichet) →
//        Sortie (Fin du parcours)

    }

    public static void testMonde1(){
        Monde monde = new Monde() ;
        Etape balade = new Activite("balade au zoo", 20,3) ;
        Etape accesToboggan = new Guichet("accès au toboggan",5);
        Etape toboggan = new ActiviteRestreinte("toboggan",8,2) ;

        balade.ajouterSuccesseur(accesToboggan);
        accesToboggan.ajouterSuccesseur(toboggan);

        monde.ajouter(balade,accesToboggan,toboggan);
        monde.aCommeEntree(balade);
        monde.aCommeSortie(toboggan);

        Simulation simulation = new Simulation();
        simulation.simuler(monde);

    }


}
