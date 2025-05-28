package twisk.mondeIG;

import javafx.application.Platform;
import twisk.ClientTwisk;
import twisk.exceptions.MondeException;
import twisk.monde.*;
import twisk.outils.ClassLoaderPerso;
import twisk.outils.FabriqueNumero;
import twisk.simulation.Client;
import twisk.simulation.Simulation;
import twisk.vues.Observateur;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;

public class SimulationIG implements Observateur {
    private MondeIG mondeIG;
    private CorrespondancesEtapes correspondancesEtapes;
    private Object simulationObject;

    public SimulationIG(MondeIG mondeIG){

        this.mondeIG = mondeIG;
        this.correspondancesEtapes = new CorrespondancesEtapes();
    }
    
    /*
    * au moins une entree et une sortie
    * pas de circuit
    * une (seule) activite apres un guichet, warning : Une activite restreinte n'a q'un seul predecesseur qui est un guichet .
    * Toutes les etapes sont accessibles & co-accessibles.
    * Une activite restreinte n'est pas une entree.
    * Un guichet n'est pas une sortie.
    *
    * */

    private void verifierMondeIG() throws MondeException {
        if(!mondeIG.auMoinsUneEntree()){
            throw  new MondeException("Le monde doit avoir au moins une entree") ;
        }
        if(!mondeIG.auMoinsUneSortie()){
            throw  new MondeException("Le monde doit avoir au moins une sortie") ;
        }
        for(EtapeIG etapeIG : mondeIG){
            if(etapeIG.estUnGuichet() && etapeIG.estSortie()){
                throw new MondeException(etapeIG.getNom() + " ne peut pas être une sortie.") ;
            }
            verifierGuichetSuiviParGuichet(etapeIG);
            if(etapeIG.estUnGuichet() && etapeIG.getNbSuccesseurs() != 1){
                throw new MondeException(etapeIG.getNom() + " doit avoir exactement une activité comme successeur.") ;
            }
            if(etapeIG.estUneActiviteRestreinte() && etapeIG.estEntree()){
                throw new MondeException("L'activité restreinte "+ etapeIG.getNom()+ "ne doit pas être une entree.") ;
            }
            if(etapeIG.estUneActiviteRestreinte() && etapeIG.getNbPredecesseurs() != 1){
                throw new MondeException("L'activité restreinte "+etapeIG.getNom() + " doit avoir exactement un prédecesseur.") ;
            }
            mondeIG.resetAccessibilites() ; //
            if(!mondeIG.estAccessible(etapeIG)){
                throw new MondeException("l'étape "+etapeIG.getNom()+" n'est pas accessible.") ;
            }
            if(!mondeIG.meneAUneSortie(etapeIG)){
                throw new MondeException("l'étape "+etapeIG.getNom()+" ne méne pas à une sortie.") ;
            }
        }
    }

    private void verifierGuichetSuiviParGuichet(EtapeIG etapeIG) throws MondeException{
        Iterator<EtapeIG> iteratorSucc = etapeIG.iteratorSuccesseur();
        while(iteratorSucc.hasNext()){
            EtapeIG successeur = iteratorSucc.next();
            if(etapeIG.estUnGuichet() && successeur.estUnGuichet()){
                throw new MondeException(etapeIG.getNom()+" ne doit pas être suivi par "+successeur.getNom() +".") ;
            }
        }
    }

    private Monde creerMonde() {
        Monde monde = new Monde();
        creerEtapesEtCorrespondances(monde, correspondancesEtapes); // ajouter les etapes dans le monde et faire la correspondance.
        ajouterSuccesseurs(correspondancesEtapes); // faire le lien entre les etapes du monde
        return monde;
    }

    private void creerEtapesEtCorrespondances(Monde monde, CorrespondancesEtapes correspondancesEtapes) {
        for (EtapeIG etapeIG : mondeIG) {
            Etape etape = creerEtapeDepuisEtapeIG(etapeIG); // Guichet, Activite, ActiviteRestreinte ?
            monde.ajouter(etape);
            if (etapeIG.estEntree()) {
                monde.aCommeEntree(etape);
            }
            if (etapeIG.estSortie()) {
                monde.aCommeSortie(etape);
            }
            correspondancesEtapes.ajouter(etapeIG, etape); // ajouter la correponsdance et l'utiliser pour faire le liens entre les etapes directement.
        }
    }

    private Etape creerEtapeDepuisEtapeIG(EtapeIG etapeIG) {
        if (etapeIG.estUnGuichet()) {
            GuichetIG guichetIG = (GuichetIG) etapeIG;
            return new Guichet(guichetIG.getNom(), guichetIG.getNbJetons());
        } else if (etapeIG.estUneActiviteRestreinte()) {
            ActiviteIG activiteIG = (ActiviteIG) etapeIG;
            return new ActiviteRestreinte(activiteIG.getNom(), activiteIG.getTemps(), activiteIG.getDelai());
        } else { // Activite
            ActiviteIG activiteIG = (ActiviteIG) etapeIG;
            return new Activite(activiteIG.getNom(), activiteIG.getTemps(), activiteIG.getDelai());
        }
    }

    private void ajouterSuccesseurs(CorrespondancesEtapes correspondancesEtapes) {
        for (EtapeIG etapeIG : mondeIG) {
            Etape etape = correspondancesEtapes.get(etapeIG);
            Iterator<EtapeIG> iteratorSucc = etapeIG.iteratorSuccesseur();
            while (iteratorSucc.hasNext()) {
                EtapeIG successeur = iteratorSucc.next();
                etape.ajouterSuccesseur(correspondancesEtapes.get(successeur));
            }
        }
    }

    public void simuler() throws MondeException{
        verifierMondeIG();
        System.gc(); // demander au garbage collector de nettoyer (ClassLoaderPerso, etc.).
        FabriqueNumero.getInstance().reset(); // réinitialiser les compteurs pour un nouveau monde.
        Monde monde = creerMonde();
        mondeIG.setRunning(true);
        simulerMondeAvecClassLoaderPerso(monde, 5); // nbClients par defaut , à definir dynamiquement plus tard.
        mondeIG.setRunning(false);
    }
    private void simulerMondeAvecClassLoaderPerso(Monde monde, int nbClients) {
        ClassLoaderPerso classLoaderPerso = new ClassLoaderPerso(this.getClass().getClassLoader());
        try {
            // Charger la classe Simulation via le ClassLoaderPerso
            Class<?> classSimulation = classLoaderPerso.loadClass("twisk.simulation.Simulation");
            // Créer une instance de Simulation
            simulationObject = classSimulation.getDeclaredConstructor().newInstance();
            // Ajouter l'observateur AVANT de démarrer la simulation
            Method ajouterObservateur = classSimulation.getMethod("ajouterObservateur", Observateur.class);
            ajouterObservateur.invoke(simulationObject, this);

            // Configurer la simulation
            Method setNbClients = classSimulation.getMethod("setNbClients", int.class);
            setNbClients.invoke(simulationObject, nbClients);

            // Lancer la simulation
            Method simuler = classSimulation.getMethod("simuler", Monde.class);
            simuler.invoke(simulationObject, monde);


        }catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("Classe non trouvée", e);
        } catch (InstantiationException | IllegalAccessException | NoSuchMethodException | InvocationTargetException e) {
           // e.printStackTrace();
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de la création de l'instance ou de l'appel de la méthode", e);
        }
    }

    @Override
    public void reagir() {
        ArrayList<ClientIG> tmpClientIG = new ArrayList<>();
        try {
            Class<?> simClass = simulationObject.getClass();
            Method getIterator = simClass.getMethod("iterator");
            Iterator<?> iterator = (Iterator<?>) getIterator.invoke(simulationObject);

            while (iterator.hasNext()) {
                Object client = iterator.next();

                // Obtenir les infos du client via réflexion
                Method getEtape = client.getClass().getMethod("getEtape");
                Method getNumero = client.getClass().getMethod("getNumeroClient");
                Method getRang = client.getClass().getMethod("getRang");

                Object etape = getEtape.invoke(client);
                int numero = (int) getNumero.invoke(client);
                int rang = (int) getRang.invoke(client);

                EtapeIG etapeIG = this.correspondancesEtapes.get((Etape) etape);
                if (etapeIG == null) { // l'etape ne correspond ex : sortie
                    continue;
                }

                tmpClientIG.add(new ClientIG(etapeIG, numero, rang));

            }

            this.mondeIG.setClientIG(tmpClientIG);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Erreur lors de l’accès aux clients");
        }
    }



}
