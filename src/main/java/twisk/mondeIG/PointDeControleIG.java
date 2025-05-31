package twisk.mondeIG;

import twisk.outils.FabriqueIdentifiant;

public class PointDeControleIG {
    private int PosCentreX;
    private int PosCentreY;

    private String id;
    private transient EtapeIG etape;


    public PointDeControleIG(int posCentreX, int posCentreY, EtapeIG etape) {
        PosCentreX = posCentreX;
        PosCentreY = posCentreY;
        this.etape = etape;
        this.id = FabriqueIdentifiant.getInstance().getIdentifiantPointDeControle();
    }

    public int getPosCentreX() {
        return PosCentreX;
    }

    public int getPosCentreY() {
        return PosCentreY;
    }

    public void setCoordonnee(int posCentreX, int posCentreY) {
        PosCentreX = posCentreX;
        PosCentreY = posCentreY ;
    }

    public String getId() {
        return id;
    }

    public EtapeIG getEtape() {
        return etape;
    }

    @Override
    public String toString() {
        return "PointDeControleIG{" +
                "PosCentreX=" + PosCentreX +
                ", PosCentreY=" + PosCentreY +
                ", id='" + id + '\'' +
                ", etape=" + etape +
                '}';
    }

    public void setPosCentreX(int posCentreX) {
        PosCentreX = posCentreX;
    }

    public void setPosCentreY(int posCentreY) {
        PosCentreY = posCentreY;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setEtape(EtapeIG etape) {
        this.etape = etape;
    }
}
