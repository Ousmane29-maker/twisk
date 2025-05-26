package twisk.vues;

import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import twisk.mondeIG.ClientIG;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.TailleComposants;

import java.util.Random;

public class VueClientIG extends Circle {

    public VueClientIG(ClientIG clientIG) {
        super(10); // rayon du cercle (peut être ajusté)

        // Couleur unique basée sur le numéro du client
        this.setFill(getCouleurDepuisNumero(clientIG.getNoClient()));
        // (Optionnel) Ajouter un bord noir
        this.setStroke(Color.BLACK);
        this.setStrokeWidth(1.5);
    }

    private Color getCouleurDepuisNumero(int numero) {
        // le nombre premier 137 est particulièrement bien adapté pour sa capacité à briser les régularités dans un espace circulaire (comme les teintes).
        float hue = (numero * 137) % 360; // dispersion pseudo-aléatoire
        return Color.hsb(hue, 0.7, 1.0);  // saturation 70%, brightness max
    }
}
