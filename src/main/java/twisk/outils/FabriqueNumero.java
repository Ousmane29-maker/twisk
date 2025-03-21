package twisk.outils;


/**
 * La classe FabriqueNumero génère des numéros uniques pour les étapes et les sémaphores dans une simulation.
 * Elle permet de générer de manière incrémentielle ces numéros chaque fois qu'ils sont demandés.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */
public class FabriqueNumero {

    /** Compteur pour les étapes. */
    private int cptEtape;

    /** Compteur pour les sémaphores. */
    private int cptSemaphore;


    /** Instance unique de la fabrique de numéros (singleton). */
    private static FabriqueNumero instance = new FabriqueNumero();


    /**
     * Constructeur privé de la classe FabriqueNumero.
     * Initialise les compteurs : cptEtape à 0 et cptSemaphore à 1.
     * Ce constructeur est privé afin de garantir qu'une seule instance de la classe est utilisée (singleton).
     */
    private FabriqueNumero() {
        this.cptEtape = 0;
        this.cptSemaphore = 1; // les semaphores commencent a partir de 1
    }


    /**
     * Retourne l'instance unique de la FabriqueNumero (Singleton).
     * @return L'instance unique de la fabrique de numéros.
     */
    public static FabriqueNumero getInstance() {
        return instance;
    }


    /**
     * Génère le prochain numéro pour une étape.
     * Le compteur des étapes est incrémenté à chaque appel de cette méthode et renvoie le numéro de l'étape actuel.
     * @return Le numéro unique de l'étape.
     */
    public int getNumeroEtape(){
        return cptEtape++ ;

    }

    /**
     * Génère le prochain numéro pour un sémaphore.
     * Le compteur des sémaphores est incrémenté à chaque appel de cette méthode et renvoie le numéro du sémaphore actuel.
     * @return Le numéro unique du sémaphore.
     */
    public int getNumeroSemaphore(){
        return cptSemaphore++ ;
    }


    /**
     * Réinitialise les compteurs des étapes et des sémaphores.
     * Remet à zéro le compteur des étapes et réinitialise le compteur des sémaphores à 1.
     */
    public void reset(){
        this.cptEtape = 0;
        this.cptSemaphore = 1 ;
    }



}

