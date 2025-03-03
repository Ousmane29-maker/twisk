package twisk.simulation;

import twisk.monde.Monde;

public class Simulation {
    public Simulation() {

    }
    public void simuler(Monde monde){
        System.out.println(monde.toString());
        System.out.println(monde.toC()); // affichage du toC de monde.
    }

}
