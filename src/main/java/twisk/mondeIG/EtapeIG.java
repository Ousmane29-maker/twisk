package twisk.mondeIG;

import twisk.outils.FabriqueIdentifiant;

import java.util.*;

public abstract class EtapeIG implements Iterable<PointDeControleIG> {
    protected ArrayList<PointDeControleIG> pointDeControles;
    protected String nom;
    protected String identifiant;
    protected int posX;
    protected int posY;
    protected int largeur;
    protected int hauteur;

    protected boolean entree = false;
    protected boolean sortie =  false ;

    protected  transient ArrayList<EtapeIG> successeurs ;
    protected  transient ArrayList<EtapeIG> predecesseurs ;
    protected int accessible ;
    protected int coAccessible;
    protected  ArrayList<ClientIG> clientIGs;

    private boolean sensCirculation;




    public EtapeIG(String nom, int larg, int haut) {
        this.pointDeControles = new ArrayList<>();
        this.successeurs = new ArrayList<>() ;
        this.predecesseurs = new ArrayList<>() ;
        this.nom = nom;
        this.largeur = larg;
        this.hauteur = haut;
        FabriqueIdentifiant fabriqueIdentifiant = FabriqueIdentifiant.getInstance();
        this.identifiant = fabriqueIdentifiant.getIdentifiantEtape();

        Random random = new Random();
        // Aleatoire
        this.posX = random.nextInt(TailleComposants.getInstance().getLargeurFenetre() - larg) ;
        this.posY = random.nextInt(TailleComposants.getInstance().getHauteurFenetre() - (haut+haut)) ;

        initialiserPointsDeControles();
        this.accessible = 0 ;
        this.coAccessible = 0 ;

        clientIGs = new ArrayList<>();
        this.sensCirculation=false;

    }
    protected void initialiserPointsDeControles() {
        pointDeControles.add(new PointDeControleIG(posX + largeur, posY + hauteur / 2, this)); // droite
        pointDeControles.add(new PointDeControleIG(posX, posY + hauteur / 2, this));           // gauche
    }

    public void relocatePdcs() {
        // droite
        pointDeControles.get(0).setCoordonnee(posX + largeur, posY + hauteur / 2);
        // gauche
        pointDeControles.get(1).setCoordonnee(posX, posY + hauteur / 2);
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
        return pointDeControles.iterator() ;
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
        return pointDeControles.get(0) ;
    }
    public PointDeControleIG getPdcGauche(){
        return pointDeControles.get(1) ;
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

    public boolean estUneActivite() {
        return false;
    }
    public boolean estUnGuichet() {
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

    public boolean estUneActiviteRestreinte(){
        return false ;
    }


    public void nettoyerClients(){
        this.clientIGs.clear();
    }

    public void ajouterClients(ClientIG clientIG){
        this.clientIGs.add(clientIG);
    }

    public boolean getSensCirculation() {
        return sensCirculation;
    }


    public void setSensCirculation(boolean sensCirculation) {
        this.sensCirculation = sensCirculation;
    }

    public Iterator<ClientIG> iteratorClient() {
        return clientIGs.iterator();
    }

    public ArrayList<PointDeControleIG> getPointDeControles() {
        return pointDeControles;
    }

    public void setPointDeControles(ArrayList<PointDeControleIG> pointDeControles) {
        this.pointDeControles = pointDeControles;
    }

    public void setIdentifiant(String identifiant) {
        this.identifiant = identifiant;
    }

    public void setLargeur(int largeur) {
        this.largeur = largeur;
    }

    public void setHauteur(int hauteur) {
        this.hauteur = hauteur;
    }

    public boolean isEntree() {
        return entree;
    }

    public void setEntree(boolean entree) {
        this.entree = entree;
    }

    public boolean isSortie() {
        return sortie;
    }

    public void setSortie(boolean sortie) {
        this.sortie = sortie;
    }

    public ArrayList<EtapeIG> getSuccesseurs() {
        return successeurs;
    }

    public void setSuccesseurs(ArrayList<EtapeIG> successeurs) {
        this.successeurs = successeurs;
    }

    public ArrayList<EtapeIG> getPredecesseurs() {
        return predecesseurs;
    }

    public void setPredecesseurs(ArrayList<EtapeIG> predecesseurs) {
        this.predecesseurs = predecesseurs;
    }

    public ArrayList<ClientIG> getClientIGs() {
        return clientIGs;
    }

    public void setClientIGs(ArrayList<ClientIG> clientIGs) {
        this.clientIGs = clientIGs;
    }

    public boolean isSensCirculation() {
        return sensCirculation;
    }
}
