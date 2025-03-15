package twisk.monde;

import twisk.outils.FabriqueNumero;

import java.text.Normalizer;
import java.util.Iterator;

public abstract class Etape implements Iterable<Etape> {
    protected String nom ;
    protected GestionnaireEtapes gestionnaireEtapes;
    protected int numEtape ;

    public Etape(String nom){

        this.nom = nom;
        this.gestionnaireEtapes = new GestionnaireEtapes();
        this.numEtape = FabriqueNumero.getInstance().getNumeroEtape();

    }

    public String getNom() {

        return nom;
    }


    public int getNumEtape(){

        return numEtape;
    }

    public void ajouterSuccesseur(Etape ... e){

        gestionnaireEtapes.ajouter(e);

    }


    public int nbSuccesseurs(){

        return gestionnaireEtapes.nbEtapes();
    }

    public  boolean estUneActivite(){
        return false ;
    }

    public boolean estUnGuichet(){
        return false ;
    }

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

        //

        return sc.toString();
    }


    public Iterator<Etape> iterator(){
       return gestionnaireEtapes.iterator();
    }

    public abstract String toC();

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
