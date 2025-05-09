package twisk.monde;

import java.util.Iterator;

/**
 * Représente le monde dans lequel évoluent les étapes d'une simulation.
 * Le monde contient des étapes, une entrée et une sortie.
 * @author Ousmane Dia, étudiant à l'Université de Lorraine
 * @author Xiao Qin, étudiant à l'Université de Lorraine
 * @version 1.0
 */

public class Monde implements Iterable<Etape>{

    /** Gestionnaire des étapes dans le monde. */
    private GestionnaireEtapes lesEtapes;

    /** Sas d'entrée dans le monde. */
    private SasEntree entree;

    /** Sas de sortie dans le monde. */
    private SasSortie sortie;

    /**
     * Construction
     * Ajoute l'entrée et la sortie .
     */

    public Monde(){

        this.lesEtapes = new GestionnaireEtapes();
        this.entree = new SasEntree();
        this.sortie = new SasSortie();
        ajouter(entree,sortie);
    }

    /**
     * Associe des étapes comme successeurs de l'entrée du monde.
     * @param etapes les étapes à ajouter comme successeurs de l'entrée.
     */

    public void aCommeEntree(Etape...etapes){

        for(Etape etape: etapes){
            entree.ajouterSuccesseur(etape);
        }

    }

    /**
     * Definie des étapes comme sortie.
     * @param etapes les étapes à ajouter comme sortie.
     */

    public void aCommeSortie(Etape...etapes){

        for(Etape etape: etapes){
            etape.ajouterSuccesseur(sortie);
        }

    }

    /**
     * Ajoute des étapes à la liste des étapes du monde.
     * @param etapes les étapes à ajouter au monde.
     */
    public void ajouter(Etape...etapes){

        lesEtapes.ajouter(etapes);

    }


    /**
     * Retourne le nombre total d'étapes dans le monde.
     * @return le nombre d'étapes.
     */
    public int nbEtapes(){

        return lesEtapes.nbEtapes();

    }

    /**
     * Retourne le nombre de guichets présents dans le monde.
     * @return le nombre de guichets.
     */
    public int nbGuichets(){
        int count = 0;
        for(Etape etape: lesEtapes){
            if(etape.estUnGuichet()){
                count++;
            }
        }
        return count;
    }


    /**
     * Permet d'itérer sur les étapes du monde.
     * @return un itérateur sur les étapes.
     */
    public Iterator<Etape> iterator(){

        return lesEtapes.iterator();

    }

    /**
     * Retourne l'entrée du monde.
     * @return l'entrée du monde.
     */
    public SasEntree getEntree() {
        return entree ;
    }


    /**
     * Retourne un tableau représentant les jetons des guichets du monde.
     * @return un tableau d'entiers représentant les jetons des guichets.
     */

    public int[] getJetonsGuichets() {
        int[] jetons = new int[nbGuichets()];
        for (Etape etape : lesEtapes) {
            if (etape.estUnGuichet()) {
                Guichet guichet = (Guichet) etape;
                jetons[guichet.getNumSemaphore() - 1] = guichet.getNbJetons();
            }
        }
        return jetons;
    }


    /**
     * Retourne une représentation sous forme de chaîne de caractères de toutes les étapes du monde.
     * @return une chaîne de caractères représentant les étapes du monde.
     */
    @Override
    public String toString() {
        StringBuilder sc = new StringBuilder();
        for (Etape e : lesEtapes) {
            sc.append(e.toString());
        }
        return sc.toString();
    }


    /**
     * Génère le code C correspondant à la simulation du monde.
     * @return une chaîne de caractères contenant le code C généré pour la simulation.
     */
    public String toC(){
        StringBuilder sc = new StringBuilder();
        //header dans clientC
        sc.append("#include <stdio.h>\n");
        sc.append("#include \"def.h\"\n");  // def.h est bien copié dans /tmp/twisk/

        for (Etape etape : lesEtapes) {
            String constanteNumEtape = etape.genererConstanteNumEtape();
            sc.append("#define ").append(constanteNumEtape).append(" ").append(etape.getNumEtape()).append("\n");
            if(etape.estUnGuichet()){
                Guichet guichet = (Guichet) etape;
                String constanteNumSemaphore = guichet.genererConstanteNumSemaphore();
                sc.append("#define ").append(constanteNumSemaphore).append(" ").append(guichet.getNumSemaphore()).append("\n");
            }
        }
        //body
        // la fonction rand_int
        sc.append("\nint rand_int(int n) { \n") ;
        sc.append("return ").append("(rand()/(float) RAND_MAX) * n ; ") ;
        sc.append("\n}\n");
        // la fonction simulation
        sc.append("\nvoid simulation(int ids){ \n");

        if(entree!= null){
            sc.append(entree.toC());
        }

        //fin
        sc.append("}\n");

        return sc.toString();

    }



}
