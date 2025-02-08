package twisk;

import twisk.monde.*;
import twisk.simulation.Simulation;

public class ClientTwisk {

    public static void main(String[] args){

        testMonde1();
        testMonde2();
    }

    private static void testMonde2() {

        Monde monde = new Monde();
        Activite baladeZoo = new Activite("balade au Zoo", 10, 2);
        Guichet guichet = new Guichet("acces au toboggan", 2);
        Activite toboggan = new Activite("toboggan", 20, 5);
        monde.aCommeEntree(baladeZoo);
        monde.aCommeSortie(toboggan);
        baladeZoo.ajouterSuccesseur(guichet);
        guichet.ajouterSuccesseur(toboggan);

        Simulation simulation = new Simulation();
        simulation.simuler(monde);
    }

    public static void testMonde1(){
        Monde monde = new Monde() ;
        Etape balade = new Activite("balade au zoo", 20,3) ;
        Etape accesToboggan = new Guichet("accès au toboggan",5);
        Etape toboggan = new ActiviteRestreinte("toboggan",8,2) ;

        balade.ajouterSuccesseur(accesToboggan);
        accesToboggan.ajouterSuccesseur(toboggan);

        monde.ajouter(balade,accesToboggan,toboggan);
        monde.aCommeEntree(balade);
        monde.aCommeSortie(toboggan);

        Simulation simulation = new Simulation();
        simulation.simuler(monde);

    }


}
