package twisk;

import twisk.monde.*;
import twisk.outils.ClassLoaderPerso;
import twisk.outils.FabriqueNumero;
import twisk.simulation.Simulation;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ClientTwisk {

    public static void main(String[] args){
//       System.out.println(("---TOBOGAN---"));
//        testMonde1();
//
//        System.gc(); // demander au garbage collector de nettoyer (ClassLoaderPerso, etc.).
//        FabriqueNumero.getInstance().reset(); // réinitialiser les compteurs pour un nouveau monde.
//        System.out.println(("\n---HOPITAL--- "));
//        testMonde2();

        System.gc();
        FabriqueNumero.getInstance().reset();
        testMonde3();
    }

    private static void testMonde2() {

        Monde monde = new Monde();
        Etape accueil = new Guichet("Accueil administratif", 10);
        Etape salle_attente = new ActiviteRestreinte("Salle d'attente", 5,2);
        Etape consultation = new Activite("Consultation avec un médecin", 4,2);
        Etape secretariat = new Guichet("Passage au secrétariat médical", 6);
        Etape prise_de_sang = new Activite("Prise de sang",3,1);
        Etape radiographie = new Activite("Radiographie", 2,1);
        Etape attente_resultats = new Activite("Salle d'attente des résultats", 5,2);
        Etape diagnostic = new Activite("Diagnostic et explication au patient", 4,3);
        Etape pharmacie = new Guichet("Pharmacie", 5);
        Etape paiement = new ActiviteRestreinte( "Facturation et paiement", 3,2);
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

        simulerMondeAvecClassLoaderPerso(monde, 5);
    }

    public static void testMonde1(){
        Monde monde = new Monde() ;
        Etape balade = new Activite("balade au zoo", 6,3) ;
        Etape accesToboggan = new Guichet("accès au tobaggan",2);
        Etape toboggan = new ActiviteRestreinte("toboggan",5,2) ;

        balade.ajouterSuccesseur(accesToboggan);
        accesToboggan.ajouterSuccesseur(toboggan);

        monde.ajouter(balade,accesToboggan,toboggan);
        monde.aCommeEntree(balade);
        monde.aCommeSortie(toboggan);
        simulerMondeAvecClassLoaderPerso(monde, 4);

    }

    public static void testMonde3(){
        Monde monde = new Monde() ;
        Etape balade = new Activite("balade au zoo", 6,3) ;
        Etape fishing = new Activite("fishing", 5, 3);

        monde.ajouter(balade,fishing);
        monde.aCommeEntree(balade, fishing);
        monde.aCommeSortie(fishing, balade);

        simulerMondeAvecClassLoaderPerso(monde, 6);


    }

    private static void simulerMondeAvecClassLoaderPerso(Monde monde, int nbClients) {
        ClassLoaderPerso classLoaderPerso = new ClassLoaderPerso(ClientTwisk.class.getClassLoader());
        try {
            // Charger la classe Simulation via le ClassLoaderPerso
            Class<?> classSimulation = classLoaderPerso.loadClass("twisk.simulation.Simulation");
            // Créer une instance de Simulation avec le constructeur par défaut
            Object simulationObject = classSimulation.getDeclaredConstructor().newInstance();
            // Appeler la méthode setNbClients sur l'objet Simulation
            Method setNbClients = classSimulation.getMethod("setNbClients", int.class);
            setNbClients.invoke(simulationObject, nbClients);
            // Appeler la méthode simuler sur l'objet Simulation
            Method simuler = classSimulation.getMethod("simuler", Monde.class);
            simuler.invoke(simulationObject, monde);

        }catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("Classe non trouvée", e);
        } catch (InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la création de l'instance ou de l'appel de la méthode", e);
        }
    }







}
