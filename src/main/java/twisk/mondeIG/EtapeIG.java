package twisk.mondeIG;

import twisk.outils.FabriqueIdentifiant;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Random;

public abstract class EtapeIG implements Iterable<PointDeControleIG> {
    protected PointDeControleIG[] pointDeControles; // dans le sens des aiguis d'une montre
    protected String nom;
    protected String identifiant;
    protected int posX;
    protected int posY;
    protected int largeur;
    protected int hauteur;

    protected boolean entree = false;
    protected boolean sortie =  false ;

    Random random = new Random();

    public EtapeIG(String nom, int larg, int haut) {
        this.nom = nom;
        this.largeur = larg;
        this.hauteur = haut;
        FabriqueIdentifiant fabriqueIdentifiant = FabriqueIdentifiant.getInstance();
        this.identifiant = fabriqueIdentifiant.getIdentifiantEtape();

        // Aleatoire
        this.posX = random.nextInt(TailleComposants.getInstance().getLargeurFenetre() - larg) ;
        this.posY = random.nextInt(TailleComposants.getInstance().getHauteurFenetre() - (haut+haut)) ;

        initialiserPointsDeControles();
    }

    private void initialiserPointsDeControles(){
        pointDeControles = new PointDeControleIG[4] ;
        PointDeControleIG pdcGauche = new PointDeControleIG(posX, posY+hauteur/2, this) ;
        PointDeControleIG pdcDroite = new PointDeControleIG(posX + largeur, posY+hauteur/2, this) ;
        PointDeControleIG pdcBas = new PointDeControleIG(posX+largeur/2,posY+hauteur, this) ;
        PointDeControleIG pdcHaut = new PointDeControleIG(posX+largeur/2, posY, this) ;
        pointDeControles[0] = pdcHaut ;
        pointDeControles[1] = pdcDroite ;
        pointDeControles[2] = pdcBas ;
        pointDeControles[3] = pdcGauche ;
    }

    public void relocatePdcs(){
        pointDeControles[0].setCoordonnee(posX+largeur/2, posY);
        pointDeControles[1].setCoordonnee(posX + largeur, posY+hauteur/2);
        pointDeControles[2].setCoordonnee(posX+largeur/2,posY+hauteur);
        pointDeControles[3].setCoordonnee(posX, posY+hauteur/2);
    }

    public String getNom() {
        return nom;
    }

    public String getIdentifiant() {
        return identifiant;
    }

    public int getPosX() {
        return posX;
    }

    public int getPosY() {
        return posY;
    }

    public int getLargeur() {
        return largeur;
    }

    public int getHauteur() {
        return hauteur;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPosX(int posX) {
        this.posX = posX;
    }

    public void setPosY(int posY) {
        this.posY = posY;
    }

    public abstract String toString() ;

    public Iterator<PointDeControleIG> iterator(){
        return Arrays.stream(pointDeControles).iterator() ;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        EtapeIG etapeIG = (EtapeIG) o;
        return Objects.equals(identifiant, etapeIG.identifiant);
    }


    // pour les tests :
    public PointDeControleIG getPdcDroite(){
        return pointDeControles[1] ;
    }
    public PointDeControleIG getPdcGauche(){
        return pointDeControles[3] ;
    }

    public void setEntree() {
        this.entree = !entree ;
    }

    public boolean estEntree(){
        return entree ;
    }

    public void setSortie() {
        this.sortie = !sortie ;
    }

    public boolean estSortie(){
        return sortie ;
    }

    public boolean estActivite() {
        return false;
    }


}
