package twisk.outils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import twisk.mondeIG.ArcIG;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;

import java.io.FileWriter;
import java.io.IOException;
/**
 * Class permettant de sauvegarder un mondeIG au format JSON.
 */
public class SaveMondeIG {

    private Gson gson;
    /**
     * Constructeur de la class.
     */
    public SaveMondeIG() {
        this.gson = new GsonBuilder()
                .registerTypeAdapter(EtapeIG.class, new EtapeIGTypeAdapter())
                .registerTypeAdapter(MondeIG.class, new MondeIGTypeAdapter())
                .registerTypeAdapter(ArcIG.class, new ArcIGTypeAdapter())
                .setPrettyPrinting()
                .create();
    }
    /**
     * Méthode pour créer le fichier JSON.
     * @param mondeIG mondeIG.
     */
    public void creerMondeJSON(MondeIG mondeIG) {
        try (FileWriter fileWriter = new FileWriter("./Sauvegarde_" + mondeIG.getNom() + ".json")) {
            gson.toJson(mondeIG, fileWriter);
        } catch (IOException exception) {
            System.out.println(exception.getMessage());
        }
    }
}


