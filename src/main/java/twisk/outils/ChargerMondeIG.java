package twisk.outils;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import javafx.stage.FileChooser;
import twisk.mondeIG.ArcIG;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
/**
 * Class pour charger le MondeIG sauvegardé au format JSON.
 */
public class ChargerMondeIG {
    /**
     * Constructeur vide.
     */
    public ChargerMondeIG() {
    }
    /**
     * Méthode convertissant le fichier JSON en objet MondeIG.
     * @return MondeIG.
     */
    public MondeIG chargerMondeIG() {
        Gson gson = new GsonBuilder()
                .registerTypeAdapter(EtapeIG.class, new EtapeIGTypeAdapter())
                .registerTypeAdapter(MondeIG.class, new MondeIGTypeAdapter())
                .registerTypeAdapter(ArcIG.class, new ArcIGTypeAdapter())
                .setPrettyPrinting()
                .create();

        try {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Ouvrir le fichier");
            File selectedFile = fileChooser.showOpenDialog(null);
            if (selectedFile != null) {
                try (FileReader fr = new FileReader(selectedFile.getAbsolutePath())) {
                    MondeIG loadedMondeIG = gson.fromJson(fr, MondeIG.class);
                    return loadedMondeIG;
                } catch (JsonIOException | JsonSyntaxException e) {
                    System.out.println("Erreur lors de la lecture du fichier JSON : " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Erreur lors de la fermeture du FileReader : " + e.getMessage());
        }
        return null;
    }
}
