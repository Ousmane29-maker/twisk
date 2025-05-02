package twisk.mondeIG;

import java.util.Objects;

public abstract class ArcIG {
    protected PointDeControleIG pdc1 ;
    protected PointDeControleIG pdc2 ;

    public ArcIG(PointDeControleIG pdc1, PointDeControleIG pdc2) {
        this.pdc1 = pdc1;
        this.pdc2 = pdc2;
    }

    public PointDeControleIG getPdc1() {
        return pdc1;
    }

    public PointDeControleIG getPdc2() {
        return pdc2;
    }

    public boolean estUneCourbe() {
        return false ;
    }

    public EtapeIG getEtape1(){
        return pdc1.getEtape();
    }

    public EtapeIG getEtape2(){
        return pdc2.getEtape();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ArcIG arcIG = (ArcIG) o;
        return Objects.equals(pdc1, arcIG.pdc1) && Objects.equals(pdc2, arcIG.pdc2);
    }

    @Override
    public String toString() {
        return "ArcIG{" +
                "pdc1=" + pdc1 +
                ", pdc2=" + pdc2 +
                '}';
    }
}
