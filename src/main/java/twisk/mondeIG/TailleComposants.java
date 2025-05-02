package twisk.mondeIG;

public class TailleComposants {

    // Dimensions pour une Activité
    private static final int largeurActivite = 230;
    private static final int hauteurActivite = 90;

    // Dimensions pour un Guichet
    private static final int largeurGuichet = 300;
    private static final int hauteurGuichet = 65;

    // Dimensions pref de la zone clients
    private static final int largeurPrefZoneClient = 160;
    private static final int hauteurPrefZoneClient = 50;
    // Dimensions pref de la zone clients d'un guichet
    private static final int largeurPrefZoneClientGuichet = 180;
    private static final int hauteurPrefZoneClientGuichet = 40;
    private static final int nbCasesGuichet = 10;
    private static final int gapZoneClientGuichet = 2 ;


    // Dimensions pour la fenetre
    private static final int largeurFenetre = 1300;
    private static final int hauteurFenetre = 900;

    // rayon des points de controles
    private static final int rayonPointDeControle = 7;

    // longueur cote du triangle
    private static final int longueurCoteTriangle = 20;

    //TempsMax pour les activites
    private static final int tempsMax = 100 ;

    // utiliser pour limiter les activites apres un DnD trop fort.
    private static final int marginRelocateEtape = 8;

    private TailleComposants() {
    }
    private static TailleComposants instance = new TailleComposants();
    public static TailleComposants getInstance() {
        return instance;
    }

    public int getLargeurActivite() {
        return largeurActivite;
    }

    public int getHauteurActivite() {
        return hauteurActivite;
    }

    public int getLargeurFenetre(){
        return largeurFenetre ;
    }
    public int getHauteurFenetre(){
        return hauteurFenetre ;
    }

    public int getLargeurPrefZoneClient(){
        return largeurPrefZoneClient;
    }

    public int getHauteurPrefZoneClient(){
        return hauteurPrefZoneClient ;
    }

    public int getRayonPointDeControle(){
        return rayonPointDeControle ;
    }

    public int getLongueurCoteTriangle(){
        return longueurCoteTriangle ;
    }


    public int getTempsMax(){
        return tempsMax;
    }

    public int getMarginRelocateEtape(){
        return marginRelocateEtape ;
    }

    public int getLargeurGuichet() {
        return largeurGuichet ;
    }

    public int getHauteurGuichet() {
        return hauteurGuichet ;
    }

    public int getNbCasesGuichet(){
        return nbCasesGuichet;
    }

    public int getGapZoneClientGuichet(){
        return gapZoneClientGuichet ;
    }

    public int getLargeurPrefZoneClientGuichet() {
        return largeurPrefZoneClientGuichet ;
    }

    public int getHauteurPrefZoneClientGuichet() {
        return hauteurPrefZoneClientGuichet ;
    }
}

