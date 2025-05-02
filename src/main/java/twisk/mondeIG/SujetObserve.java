package twisk.mondeIG;

import twisk.vues.Observateur;

import java.util.ArrayList;

public class SujetObserve {

    ArrayList<Observateur> observateurs;
    public SujetObserve() {
        this.observateurs = new ArrayList<>() ;
    }

    public void ajouterObservateur(Observateur o){
        this.observateurs.add(o) ;
    }
    public void notifierObservateurs(){
        for(Observateur o : observateurs){
            o.reagir();
        }
    }
}
