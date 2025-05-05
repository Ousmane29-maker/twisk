package twisk.mondeIG;

import twisk.exceptions.MondeException;

import java.util.Iterator;

public class SimulationIG {
    private MondeIG mondeIG;

    public SimulationIG(MondeIG mondeIG){
        this.mondeIG = mondeIG;
    }
    /*
    * au moins une entree et une sortie
    * pas de circuit
    * une (seule) activite apres un guichet, warning : Une activite restreinte n'a q'un seul predecesseur qui est un guichet .
    * Toutes les etapes sont accessibles & co-accessibles.
    * Une activite restreinte n'est pas une entree.
    * Un guichet n'est pas une sortie.
    *
    * */

    private void verifierMondeIG() throws MondeException {
        if(!mondeIG.auMoinsUneEntree()){
            throw  new MondeException("Le monde doit avoir au moins une entree") ;
        }
        if(!mondeIG.auMoinsUneSortie()){
            throw  new MondeException("Le monde doit avoir au moins une sortie") ;
        }
        for(EtapeIG etapeIG : mondeIG){
            if(etapeIG.estGuichet() && etapeIG.estSortie()){
                throw new MondeException(etapeIG.getNom() + " ne peut pas être une sortie.") ;
            }
            verifierGuichetSuiviParGuichet(etapeIG);
            if(etapeIG.estGuichet() && etapeIG.getNbSuccesseurs() != 1){
                throw new MondeException(etapeIG.getNom() + " doit avoir exactement une activité comme successeur.") ;
            }
            if(etapeIG.estActiviteRestreinte() && etapeIG.estEntree()){
                throw new MondeException("L'activité restreinte "+ etapeIG.getNom()+ "ne doit pas être une entree.") ;
            }
            if(etapeIG.estActiviteRestreinte() && etapeIG.getNbPredecesseurs() != 1){
                throw new MondeException("L'activité restreinte "+etapeIG.getNom() + " doit avoir exactement un prédecesseur.") ;
            }
            mondeIG.resetAccessibilites() ; //
            if(!mondeIG.estAccessible(etapeIG)){
                throw new MondeException("l'étape "+etapeIG.getNom()+" n'est pas accessible.") ;
            }
            if(!mondeIG.meneAUneSortie(etapeIG)){
                throw new MondeException("l'étape "+etapeIG.getNom()+" ne méne pas à une sortie.") ;
            }
        }
    }

    private void verifierGuichetSuiviParGuichet(EtapeIG etapeIG) throws MondeException{
        Iterator<EtapeIG> iteratorSucc = etapeIG.iteratorSuccesseur();
        while(iteratorSucc.hasNext()){
            EtapeIG successeur = iteratorSucc.next();
            if(etapeIG.estGuichet() && successeur.estGuichet()){
                throw new MondeException(etapeIG.getNom()+" ne doit pas être suivi par "+successeur.getNom() +".") ;
            }
        }
    }






}
