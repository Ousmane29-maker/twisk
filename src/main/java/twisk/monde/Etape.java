package twisk.monde;

import twisk.outils.FabriqueNumero;

import java.text.Normalizer;
import java.util.Iterator;

/**
 * Représente une étape dans le monde de la simulation.
 * Chaque étape a un nom, un numéro unique et peut avoir plusieurs successeurs.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */

public abstract class Etape implements Iterable<Etape> {

    /** Le nom de l'étape. */
    protected String nom;

    /** Le gestionnaire des étapes liées à cette étape. */
    protected GestionnaireEtapes gestionnaireEtapes;

    /** Le numéro unique de l'étape. */
    protected int numEtape;

    /**
     * Constructeur d'une étape.
     * Initialise le nom de l'étape et crée un gestionnaire pour les successeurs.
     * Un numéro unique est attribué à l'étape à partir de la fabrique de numéros.
     * @param nom Le nom de l'étape.
     */
    public Etape(String nom){

        this.nom = nom;
        this.gestionnaireEtapes = new GestionnaireEtapes();
        this.numEtape = FabriqueNumero.getInstance().getNumeroEtape();


    }

    /**
     * Récupère le nom de l'étape.
     * @return Le nom de l'étape.
     */
    public String getNom() {
        return nom;
    }


    /**
     * Récupère le numéro unique de l'étape.
     * @return Le numéro de l'étape.
     */
    public int getNumEtape(){
        return numEtape;
    }

    /**
     * Ajoute un ou plusieurs successeurs à cette étape.
     * @param e Les successeurs à ajouter.
     */
    public void ajouterSuccesseur(Etape ... e){

        gestionnaireEtapes.ajouter(e);

    }


    /**
     * Récupère le nombre de successeurs de cette étape.
     * @return Le nombre de successeurs.
     */
    public int nbSuccesseurs(){

        return gestionnaireEtapes.nbEtapes();
    }

    /**
     * Indique si cette étape est une activité.
     * @return false .
     */
    public  boolean estUneActivite(){
        return false ;
    }

    /**
     * Indique si cette étape est un guichet.
     * @return false.
     */
    public boolean estUnGuichet(){
        return false ;
    }


    /**
     * Retourne une représentation textuelle de l'étape sous forme de chaîne.
     * @return La représentation sous forme de chaîne de l'étape.
     */
    @Override
    public String toString() {
        StringBuilder sc = new StringBuilder();
        sc.append(nbSuccesseurs()).append(" successeur");
        if (nbSuccesseurs() > 1) {
            sc.append("s");
        }
        sc.append(" - ");
        for (Etape successeur : gestionnaireEtapes) {
            sc.append(successeur.getNom()).append(", ");
        }
        if(nbSuccesseurs() > 0){
            sc.deleteCharAt(sc.length() -2 ); //supprimer la derniere virgule
        }
        sc.append("\n") ;

        return sc.toString();
    }


    /**
     * Retourne un itérateur permettant de parcourir les successeurs de l'étape.
     * @return L'itérateur sur les successeurs de l'étape.
     */
    public Iterator<Etape> iterator(){
       return gestionnaireEtapes.iterator();
    }


    /**
     * Méthode abstraite permettant de générer le code C correspondant à cette étape.
     * Chaque type d'étape (par exemple, activité ou guichet) doit implémenter cette méthode.
     * @return Le code C généré pour cette étape.
     */
    public abstract String toC();


    /**
     * Génère une constante qui représente le numéro de l'étape sous forme de chaîne.
     * La constante est formatée pour être utilisée dans du code C.
     * Les caractères non-ASCII sont supprimés et les espaces remplacés par des underscores.
     * @return La constante représentant le numéro de l'étape, formatée pour du code C.
     */
    public String genererConstanteNumEtape() {

        // Supprime les accents
        String nomNormalise = Normalizer.normalize(nom, Normalizer.Form.NFD)
                .replaceAll("[^\\p{ASCII}]", ""); // Supprime les caractères non ASCII

        // Remplacer les espaces et caractères non valides
        String nomConstante = nomNormalise.toUpperCase()
                .replaceAll("[^A-Z0-9]", "_");//si ce ne sont pas entre A-Z ou 0-9,on va replacer par "_"

        // Vérifier que le nom ne commence pas par un chiffre
        if (nomConstante.matches("^[0-9].*")) { // ^[0-9] cad commence pas un chiffre
            nomConstante = "ETAPE_" + nomConstante;
        }

        return nomConstante +'_'+numEtape;
    }







}
