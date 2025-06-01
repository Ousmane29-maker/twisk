package twisk.mondeIG;

import twisk.exceptions.ArcAlreadyExistsException;
import twisk.exceptions.ArcSameStepException;
import twisk.exceptions.TempsException;
import twisk.exceptions.TwiskException;
import twisk.outils.FabriqueIdentifiant;
import twisk.outils.ThreadsManager;

import java.util.*;

public class MondeIG extends SujetObserve implements Iterable<EtapeIG>{
    private HashMap<String, EtapeIG> etapes;

    private ArrayList<ArcIG> arcs ;

    private ArrayList<Double> pointCliques ;

    private ArrayList<EtapeIG> etapesSelectionnees ;

    private  ArrayList<ArcIG> arcsSelectionnes ;

    private PointDeControleIG pdcDepart; // pour creer un arc avec DnD

    private int style ;

    private boolean isRunning;

    private boolean isCharge;

    private String nom;

    public MondeIG() {
        this.etapes = new HashMap<>();
        this.arcs = new ArrayList<>() ;
        this.pointCliques = new ArrayList<>(8) ;
        this.etapesSelectionnees = new ArrayList<>() ;
        arcsSelectionnes = new ArrayList<>() ;
        style = 0;
        this.ajouter("Activité"); // Par defaut le monde contient une activite.
        this.isRunning=false;
        this.isCharge=false;
        this.nom = null;
    }


    public int getNbEtapes(){
        return etapes.size();
    }
    public int getNbActivites(){
        int count = 0;
        for(EtapeIG etape : etapes.values()){
            if(etape.estUneActivite()){
                count++ ;
            }
        }
        return count ;
    }
    public void ajouter(String type){
        assert(type.equals("Activité") || type.equals("Guichet")) : "le type doit etre une activite";
        if(type.equals("Activité")){
            String nomActivite = FabriqueIdentifiant.getInstance().getNomActivite();
            // taille de l'activite
            int largeurActivite = TailleComposants.getInstance().getLargeurActivite();
            int hauteurActivite = TailleComposants.getInstance().getHauteurActivite();

            ActiviteIG activiteIG = new ActiviteIG(nomActivite, largeurActivite, hauteurActivite);
            etapes.put(activiteIG.getIdentifiant(), activiteIG);
        }else{
            // Guichet...
            String nomGuichet = FabriqueIdentifiant.getInstance().getNomGuichet();
            // taille du Guichet
            int largeurGuichet = TailleComposants.getInstance().getLargeurGuichet();
            int hauteurGuichet = TailleComposants.getInstance().getHauteurGuichet();
            GuichetIG guichetIG = new GuichetIG(nomGuichet, largeurGuichet, hauteurGuichet);
            etapes.put(guichetIG.getIdentifiant(), guichetIG) ;
        }


        notifierObservateurs();
    }


    public void ajouter(PointDeControleIG pt1, PointDeControleIG pt2, double... coords) throws TwiskException {
        assert(pt1 != null && pt2 != null) : "Les PointDeControleIGs ne doivent pas être nuls";

        if (pt1.equals(pt2) || pt1.getEtape().equals(pt2.getEtape())) {
            throw new ArcSameStepException(); // Impossible de relier une étape à elle-même
        }

        if (arcExiste(pt1, pt2)) {
            throw new ArcAlreadyExistsException(); // L'arc existe déjà
        }

        EtapeIG etapeDepart = pt1.getEtape();
        EtapeIG etapeFinale = pt2.getEtape();

        // Vérification de circuit
        if (estAccessibleDepuis(etapeDepart, etapeFinale)) {
            throw new TwiskException("interdit: un circuit est deja detecte!");
        }

        // Création de l'arc
        if (coords.length == 4) {
            arcs.add(new CourbeIG(pt1, pt2, (int) coords[0], (int) coords[1], (int) coords[2], (int) coords[3]));
        } else {
            arcs.add(new LigneDroiteIG(pt1, pt2));
        }

        etapeDepart.ajouterSuccesseur(etapeFinale);
        etapeFinale.ajouterPredecesseur(etapeDepart);
        notifierObservateurs();
    }



    private boolean arcExiste(PointDeControleIG pt1, PointDeControleIG pt2) {
        Iterator<ArcIG> it = iteratorArc() ;
        boolean existe = false;
        while(it.hasNext() && !existe){
            ArcIG arc = it.next();
            if(arc.getEtape1().equals(pt1.getEtape()) && arc.getEtape2().equals(pt2.getEtape()) ||
                    arc.getEtape1().equals(pt2.getEtape()) && arc.getEtape2().equals(pt1.getEtape())){
                existe = true ;
            }
        }
        return existe ;
    }

    public Iterator<ArcIG> iteratorArc() {
        return arcs.iterator();
    }

    @Override
    public Iterator<EtapeIG> iterator() {
        return etapes.values().iterator();
    }


    // pour les tests
    public int getNbArcs(){
        return arcs.size();
    }

    public PointDeControleIG getPointDeControleClique(Double x, Double y) {
        int rayon = TailleComposants.getInstance().getRayonPointDeControle() ;
        boolean trouve = false ;
        PointDeControleIG pointDeControleTrouve = null;
        Iterator<EtapeIG> it = iterator();
        while(it.hasNext() && !trouve){
            EtapeIG etape = it.next();
            Iterator<PointDeControleIG> itPdc = etape.iterator();
            while(itPdc.hasNext() && !trouve){
                PointDeControleIG pdc = itPdc.next();
                if((pdc.getPosCentreX() <= x + rayon  && pdc.getPosCentreX() >= x - rayon) && (pdc.getPosCentreY() <= y + rayon  && pdc.getPosCentreY() >= y - rayon)){
                    trouve = true;
                    pointDeControleTrouve = pdc;
                }
            }
        }
        return pointDeControleTrouve;
    }

    public int getStyle() {
        return style;
    }

    public void setStyle(int style) {
        this.style = style;
        notifierObservateurs();
    }

    public void setPdcDepart(PointDeControleIG pdcDepart) {
        this.pdcDepart = pdcDepart;
    }
    public PointDeControleIG getPdcDepart() {
        return pdcDepart;
    }


    public void ajouterPointsCliques(double x, double y) {
        pointCliques.add(x);
        pointCliques.add(y);
    }
    public void effacerPointsCliques(){
        pointCliques.clear();
    }

    public int sizePointsCliques() {
        return pointCliques.size();
    }
    public double getPointCliques(int i){
        return pointCliques.get(i);
    }

    public void selectionnerEtape(EtapeIG etapeIG){
        etapesSelectionnees.add(etapeIG);
        notifierObservateurs();
    }

    public void deselectionnerEtape(EtapeIG etapeIG){
        etapesSelectionnees.remove(etapeIG);
        notifierObservateurs();
    }

    public boolean estEtapeSelectionnee(EtapeIG etape){
        return etapesSelectionnees.contains(etape);
    }

    public void supprimerSelection() {
        //suprimer les etapes selectionnes ainsi que les arcs rattachés à ces etapes.
        for (EtapeIG etape : etapesSelectionnees) {
            ArrayList<ArcIG> arcsAsupprimer =  new ArrayList<>();
            //recuperation des arcs a supprimer
            for(ArcIG arc : arcs){
                if(arc.getEtape1().equals(etape) || arc.getEtape2().equals(etape)){
                    arc.getEtape1().supprimerSuccesseur(arc.getEtape2());
                    arc.getEtape2().supprimerPredecesseur(arc.getEtape1());
                    arcsAsupprimer.add(arc);
                }
            }
            arcs.removeAll(arcsAsupprimer) ; // suppression des arcs rattaches a l'etape
            etapes.entrySet().removeIf(entry -> entry.getValue().equals(etape)); // suppression de l'etape lui meme;
        }

        // supprimerSuccesseur et supprimerPredecesseur des etapes des arcs selectionnes.
        for(ArcIG arc : arcsSelectionnes){
            arc.getEtape1().supprimerSuccesseur(arc.getEtape2());
            arc.getEtape2().supprimerPredecesseur(arc.getEtape1());
        }
        //supprimer les arcs selectionnnes.
        arcs.removeAll(arcsSelectionnes) ;

        // vider les selections et notifier l'observateur
        effacerSelection();

    }


    public void renommer(String nomEtape) {
        EtapeIG etape = etapesSelectionnees.get(0); // une seule etape est selectionée.
        etape.setNom(nomEtape);
        effacerEtapeSelectionnee() ; // vider la liste des selections
        notifierObservateurs();
    }

    public boolean uneSeuleEtapeEstSelectionnee() {
        return etapesSelectionnees.size() == 1;
    }

    public boolean auMoinsUneEtapeEstSelectionnee() {
        return !etapesSelectionnees.isEmpty();
    }

    public void relocateEtape(String key, double x, double y) {
        EtapeIG etape = etapes.get(key) ;
        int hautEtape ;
        int largEtape ;
        if(etape.estUneActivite()){
            hautEtape = TailleComposants.getInstance().getHauteurActivite() ;
            largEtape = TailleComposants.getInstance().getLargeurActivite();
        }else{
            hautEtape = TailleComposants.getInstance().getHauteurGuichet() ;
            largEtape = TailleComposants.getInstance().getLargeurGuichet();
        }

        int largFenetre = TailleComposants.getInstance().getLargeurFenetre();
        int margin = TailleComposants.getInstance().getMarginRelocateEtape();

        int posX = (int) (x - largEtape/2) ;
        int posY = (int) (y - hautEtape/2) ;

        posX = Math.max(posX, margin);
        posX = (posX + largEtape) < largFenetre  ? posX : (largFenetre - largEtape - margin) ;
        posY = Math.max(posY, margin);

        // replacer l'etape
        etape.setPosX(posX);
        etape.setPosY(posY);
        // replacer les points de controles de l'etapes
        etape.relocatePdcs();
        notifierObservateurs(); // notif
    }

    public String getNomEtapeSelectionne(){
        return etapesSelectionnees.get(0).getNom();
    }

    public boolean estArcSelectionne(ArcIG arc) {
        return arcsSelectionnes.contains(arc) ;
    }

    public void deselectionnerArc(ArcIG arc) {
        arcsSelectionnes.remove(arc);
        notifierObservateurs();
    }

    public void selectionnerArc(ArcIG arc) {
        arcsSelectionnes.add(arc);
        notifierObservateurs();
    }

    public boolean auMoinsUnArcEstSelectionne() {
        return !arcsSelectionnes.isEmpty();
    }

    public void effacerSelection() {
        arcsSelectionnes.clear();
        effacerEtapeSelectionnee() ;
        notifierObservateurs();
    }


    public void definirCommeEntrees() {
        for(EtapeIG etape : etapesSelectionnees){
            etape.setEntree() ;
        }
        effacerEtapeSelectionnee() ;
        notifierObservateurs();
    }

    public void definirCommeSorties() {
        for(EtapeIG etape : etapesSelectionnees){
            etape.setSortie(); ;
        }
        effacerEtapeSelectionnee() ;
        notifierObservateurs();
    }

    public void setParametresActivite(int temps, int ecart) throws TempsException {
        if(sontParametresActiviteValides(temps, ecart)){
            ActiviteIG activite = (ActiviteIG) etapesSelectionnees.get(0); // c'est une activite forcement
            activite.setParametres(temps, ecart) ;
            effacerEtapeSelectionnee() ;
            notifierObservateurs();
        }else{
            throw new TempsException();
        }
    }

    public boolean uneSeuleActiviteEstSelectionnee(){
        return etapesSelectionnees.size() == 1 && etapesSelectionnees.get(0).estUneActivite() ;
    }
    public boolean unSeulGuichetEstSelectionnee() {
        return etapesSelectionnees.size() == 1 && !etapesSelectionnees.get(0).estUneActivite() ;
    }

    public void effacerEtapeSelectionnee(){
        etapesSelectionnees.clear();
    }

    private boolean sontParametresActiviteValides(int temps, int ecartTemps){
        int tempsMax = TailleComposants.getInstance().getTempsMax();
        return ecartTemps > 0 && ecartTemps < temps && temps < tempsMax ;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("MondeIG {\n");

        sb.append("  Etapes:\n");
        for (EtapeIG etape : etapes.values()) {
            sb.append("    ").append(etape).append("\n");
        }

        sb.append("  Arcs:\n");
        for (ArcIG arc : arcs) {
            sb.append("    ").append(arc).append("\n");
        }

        sb.append("  Points Cliqués:\n");
        for (Double point : pointCliques) {
            sb.append("    ").append(point).append("\n");
        }

        sb.append("  Etapes Sélectionnées:\n");
        for (EtapeIG etape : etapesSelectionnees) {
            sb.append("    ").append(etape).append("\n");
        }

        sb.append("  Arcs Sélectionnés:\n");
        for (ArcIG arc : arcsSelectionnes) {
            sb.append("    ").append(arc).append("\n");
        }

        sb.append("  Point de Contrôle Départ: ").append(pdcDepart).append("\n");
        sb.append("  Style: ").append(style).append("\n");

        sb.append("}");

        return sb.toString();
    }


    public void setParametreGuichet(int nbJetons) {
        GuichetIG guichet = (GuichetIG) etapesSelectionnees.get(0); // c'est un guichet forcement
        guichet.setNbJetons(nbJetons); ;
        effacerEtapeSelectionnee() ;
        notifierObservateurs();
    }

    public boolean auMoinsUneEntree(){
        for(EtapeIG etapeIG : etapes.values()){
            if(etapeIG.estEntree()){
                return true ;
            }
        }
        return false ;
    }

    public boolean auMoinsUneSortie(){
        for(EtapeIG etapeIG : etapes.values()){
            if(etapeIG.estSortie()){
                return true ;
            }
        }
        return false ;
    }

    public boolean estAccessible(EtapeIG etapeIG) {
        if (etapeIG.getAccessible() == 1) return true;
        if (etapeIG.getAccessible() == -1) return false;

        if (etapeIG.estEntree()) {
            etapeIG.setAccessible(1);
            return true;
        }
        Iterator<EtapeIG> itPredecesseur = etapeIG.iteratorPredecesseur();
        while (itPredecesseur.hasNext()) {
            EtapeIG pred = itPredecesseur.next();
            if(estAccessible(pred)){
                etapeIG.setAccessible(1) ;
                return true ;
            }
        }
        etapeIG.setAccessible(-1);
        return false;
    }
    public void resetAccessibilites() {
        for (EtapeIG e : etapes.values()) {
            e.setAccessible(0);
            e.setCoAccessible(0);
        }
    }




    public boolean meneAUneSortie(EtapeIG etapeIG) {
        if (etapeIG.getCoAccessible() == 1) return true;
        if (etapeIG.getCoAccessible() == -1) return false;

        if (etapeIG.estSortie()) {
            etapeIG.setCoAccessible(1);
            return true;
        }
        Iterator<EtapeIG> itSuccesseur = etapeIG.iteratorSuccesseur();
        while (itSuccesseur.hasNext()) {
            EtapeIG succ = itSuccesseur.next();
            if(meneAUneSortie(succ)){
                etapeIG.setCoAccessible(1);
                return true ;
            }
        }
        etapeIG.setCoAccessible(-1);
        return false;
    }

    public void setClientIG(ArrayList<ClientIG> cIG) {
        for (EtapeIG etape : etapes.values()) {
            etape.nettoyerClients();
        }
        for (ClientIG client : cIG) {
            EtapeIG etape = client.getEtapeIG();
            etape.ajouterClients(client);
        }
        notifierObservateurs();
    }


    public boolean isRunning() {
        return isRunning;
    }

    public void setRunning(boolean running) {
        isRunning = running;
        this.notifierObservateurs();
    }

    public void areterSimulation() {
        setRunning(false);
        for (EtapeIG etape : etapes.values()) {
            etape.nettoyerClients();
        }
        ThreadsManager.getInstance().detruireTout();
        notifierObservateurs();
    }

    public boolean estAccessibleDepuis(EtapeIG candidat, EtapeIG racine) {
        HashSet<EtapeIG> visites = new HashSet<>();
        return dfs(racine, candidat, visites);
    }

    private boolean dfs(EtapeIG courant, EtapeIG cible, HashSet<EtapeIG> visites) {
        if (courant.equals(cible)) {
            return true;
        }
        visites.add(courant);
        Iterator<EtapeIG> it = courant.iteratorSuccesseur();
        while (it.hasNext()) {
            EtapeIG succ = it.next();
            if (!visites.contains(succ)) {
                if (dfs(succ, cible, visites)) {
                    return true;
                }
            }
        }
        return false;
    }

    public ArrayList<ArcIG> getArcs(){
        return this.arcs;
    }



    public HashMap<String, EtapeIG> getEtapes() {
        return etapes;
    }

    public void setEtapes(HashMap<String, EtapeIG> etapes) {
        this.etapes = etapes;
    }

    public void setArcs(ArrayList<ArcIG> arcs) {
        this.arcs = arcs;
    }

    public ArrayList<Double> getPointCliques() {
        return pointCliques;
    }

    public void setPointCliques(ArrayList<Double> pointCliques) {
        this.pointCliques = pointCliques;
    }

    public ArrayList<EtapeIG> getEtapesSelectionnees() {
        return etapesSelectionnees;
    }

    public void setEtapesSelectionnees(ArrayList<EtapeIG> etapesSelectionnees) {
        this.etapesSelectionnees = etapesSelectionnees;
    }

    public ArrayList<ArcIG> getArcsSelectionnes() {
        return arcsSelectionnes;
    }

    public void setArcsSelectionnes(ArrayList<ArcIG> arcsSelectionnes) {
        this.arcsSelectionnes = arcsSelectionnes;
    }

    public boolean isCharge() {
        return isCharge;
    }

    public void setCharge(boolean charge) {
        isCharge = charge;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }


}
