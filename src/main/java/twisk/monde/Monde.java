package twisk.monde;

import java.text.Normalizer;
import java.util.Iterator;
import java.util.Locale;

public class Monde implements Iterable<Etape>{

    private GestionnaireEtapes lesEtapes;
    private SasEntree entree;
    private SasSortie sortie;

    public Monde(){

        this.lesEtapes = new GestionnaireEtapes();
        this.entree = new SasEntree();
        this.sortie = new SasSortie();
        ajouter(entree,sortie);
    }

    public void aCommeEntree(Etape...etapes){

        for(Etape etape: etapes){
            entree.ajouterSuccesseur(etape);
        }

    }

    public void aCommeSortie(Etape...etapes){

        for(Etape etape: etapes){
            etape.ajouterSuccesseur(sortie);
        }

    }

    public void ajouter(Etape...etapes){

        lesEtapes.ajouter(etapes);

    }


    public int nbEtapes(){

        return lesEtapes.nbEtapes();

    }

    public int nbGuichets(){

        int count = 0;
        for(Etape etape: lesEtapes){
            if(etape.estUnGuichet()){
                count++;
            }
        }
        return count;
    }



    public Iterator<Etape> iterator(){

        return lesEtapes.iterator();

    }

    public SasEntree getEntree() {
        return entree ;
    }

    @Override
    public String toString() {
        StringBuilder sc = new StringBuilder();
        for (Etape e : lesEtapes) {
            sc.append(e.toString());
        }
        return sc.toString();
    }



    public String toC(){
        StringBuilder sc = new StringBuilder();
        //header dans clientC
        sc.append("#include <stdio.h>\n");
        sc.append("#include \"def.h\"\n");  // def.h est bien copié dans /tmp/twisk/

        // Exemple de données simulées : (À remplacer par les vraies étapes)

        for (Etape etape : lesEtapes) {
            String constante = etape.genererNomConstante();
            sc.append("#define ").append(constante).append(" ").append(etape.getNumEtape()).append("\n");
        }

        //body
        sc.append("void simulation(int ids){ \n");
        if(entree!= null){
            sc.append(entree.toC());
        }

        //fin
        sc.append("}\n");

        return sc.toString();

    }



}
