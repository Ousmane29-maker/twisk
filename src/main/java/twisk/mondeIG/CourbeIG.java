package twisk.mondeIG;

public class CourbeIG extends ArcIG{
    private int controleX1 ;
    private int controleY1 ;
    private int controleX2 ;
    private int controleY2 ;
    public CourbeIG(PointDeControleIG pdc1, PointDeControleIG pdc2, int X1, int Y1, int X2, int Y2) {
        super(pdc1, pdc2);
        this.controleX1 = X1;
        this.controleY1 = Y1;
        this.controleX2 = X2;
        this.controleY2 = Y2;
    }

    public boolean estUneCourbe() {
        return true ;
    }

    public int getControleX1() {
        return controleX1;
    }

    public int getControleY1() {
        return controleY1;
    }

    public int getControleX2() {
        return controleX2;
    }

    public int getControleY2() {
        return controleY2;
    }

    public void setControleX1(int controleX1) {
        this.controleX1 = controleX1;
    }

    public void setControleY1(int controleY1) {
        this.controleY1 = controleY1;
    }

    public void setControleX2(int controleX2) {
        this.controleX2 = controleX2;
    }

    public void setControleY2(int controleY2) {
        this.controleY2 = controleY2;
    }

    @Override
    public String toString() {
        return "CourbeIG{" +
                "controleX1=" + controleX1 +
                ", controleY1=" + controleY1 +
                ", controleX2=" + controleX2 +
                ", controleY2=" + controleY2 +
                '}';
    }
}
