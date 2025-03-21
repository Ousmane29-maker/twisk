package twisk.monde;

import java.util.ArrayList;
import java.util.Iterator;

/**
 * Représente un gestionnaire d'étapes dans le monde de la simulation.
 * La classe permet de gérer un ensemble d'étapes, telles que les activités et les guichets, et d'ajouter de nouvelles étapes.
 * Elle fournit des méthodes pour accéder aux étapes individuelles et obtenir des informations sur le nombre d'étapes.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */

public class GestionnaireEtapes implements Iterable<Etape>{

    /** Liste des étapes associées à cette étape. */
    ArrayList<Etape> etapes;


    /**
     * Constructeur de la classe GestionnaireEtapes.
     * Initialise la liste des étapes.
     */
    public GestionnaireEtapes(){
        etapes = new ArrayList<>();
    }

    /**
     * Ajoute une ou plusieurs étapes au gestionnaire.
     * @param etapes Les étapes à ajouter au gestionnaire.
     */
    public void ajouter(Etape ... etapes){
        for(Etape etape : etapes) this.etapes.add(etape);

    }

    /**
     * Obtient le nombre d'étapes dans le gestionnaire.
     * @return Le nombre d'étapes.
     */
    public int nbEtapes(){
      return etapes.size() ;
    }

    /**
     * Obtient une étape spécifique à partir de son index.
     * @param numEtape L'index de l'étape.
     * @return L'étape à l'index spécifié.
     */
    public Etape getEtape(int numEtape){
        return etapes.get(numEtape);
    }


    /**
     * Retourne un itérateur permettant de parcourir les étapes gérées par ce gestionnaire.
     * @return Un itérateur pour les étapes.
     */
    @Override
    public Iterator<Etape> iterator() {
        return etapes.iterator() ;
    }
}
