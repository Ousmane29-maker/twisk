package twisk.monde;

import java.util.Iterator;

public abstract class Etape {
    protected String nom ;
    public Etape(String nom){

    }
    public void ajouterSuccesseur(Etape e){

    }

    public boolean estUneActivite(){
        return false ;
    }

    public boolean estUnGuichet(){
        return false ;
    }


}
