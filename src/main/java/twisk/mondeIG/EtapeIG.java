package twisk.mondeIG;

import twisk.outils.FabriqueIdentifiant;

import java.util.*;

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

    protected ArrayList<EtapeIG> successeurs ;
    protected ArrayList<EtapeIG> predecesseurs ;

    protected int accessible ;
    protected int coAccessible;

    Random random = new Random();

    public EtapeIG(String nom, int larg, int haut) {
        this.successeurs = new ArrayList<>() ;
        this.predecesseurs = new ArrayList<>() ;
        this.nom = nom;
        this.largeur = larg;
        this.hauteur = haut;
        FabriqueIdentifiant fabriqueIdentifiant = FabriqueIdentifiant.getInstance();
        this.identifiant = fabriqueIdentifiant.getIdentifiantEtape();

        // Aleatoire
        this.posX = random.nextInt(TailleComposants.getInstance().getLargeurFenetre() - larg) ;
        this.posY = random.nextInt(TailleComposants.getInstance().getHauteurFenetre() - (haut+haut)) ;

        initialiserPointsDeControles();
        this.accessible = 0 ;
        this.coAccessible = 0 ;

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
    public boolean estGuichet() {
        return false ;
    }

    public int getAccessible() {
        return accessible;
    }

    public int getCoAccessible() {
        return coAccessible ;
    }

    public void setAccessible(int a) {
        assert(a >= -1 && a <= 1) : "le parametre a doit être -1, 0 ou 1" ;
        this.accessible = a;
    }
    public void setCoAccessible(int cA) {
        assert(cA >= -1 && cA <= 1) : "le parametre cA doit être -1, 0 ou 1" ;
        this.coAccessible = cA ;
    }

    public void ajouterSuccesseur(EtapeIG etapeIG){
        successeurs.add(etapeIG);
    }

    public void supprimerSuccesseur(EtapeIG etapeIG){
        successeurs.remove(etapeIG);
    }

    public void ajouterPredecesseur(EtapeIG etapeIG){
        predecesseurs.add(etapeIG);
    }

    public void supprimerPredecesseur(EtapeIG etapeIG){
        predecesseurs.remove(etapeIG);
    }

    public Iterator<EtapeIG> iteratorSuccesseur(){
        return successeurs.iterator();
    }

    public Iterator<EtapeIG> iteratorPredecesseur(){
        return predecesseurs.iterator();
    }

    public int getNbSuccesseurs() {
        return successeurs.size() ;
    }
    public int getNbPredecesseurs() {
        return predecesseurs.size() ;
    }

    public boolean estActiviteRestreinte(){
        return false ;
    }



}
