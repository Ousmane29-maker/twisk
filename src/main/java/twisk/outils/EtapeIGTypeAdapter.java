package twisk.outils;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import twisk.mondeIG.ActiviteIG;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.GuichetIG;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Class permettant d'adapter l'EtapeIG à la sauvegarde.
 * Comme etapeIG est abstraite il faut préciser quel sont ses enfants qui vont être utilisé.
 */
public class EtapeIGTypeAdapter extends TypeAdapter<EtapeIG> {

    private Gson gson = new Gson();

    @Override
    public void write(JsonWriter out, EtapeIG value) throws IOException {
        out.beginObject();
        out.name("type").value(value.getClass().getSimpleName());
        out.name("data");
        gson.toJson(value, value.getClass(), out);
        out.endObject();
    }

    @Override
    public EtapeIG read(JsonReader in) throws IOException {
        JsonObject jsonObject = JsonParser.parseReader(in).getAsJsonObject();
        JsonElement typeElement = jsonObject.get("type");

        if (typeElement == null || typeElement.isJsonNull()) {
            throw new JsonIOException("Type field manquant ou null dans le fichier JSON");
        }

        String type = typeElement.getAsString();
        JsonElement data = jsonObject.get("data");

        if (data == null || data.isJsonNull()) {
            throw new JsonIOException("Data field manquant ou null dans le fichier JSON");
        }

        Class<? extends EtapeIG> clazz;

        switch (type) {
            case "ActiviteIG":
                clazz = ActiviteIG.class;
                break;
            case "GuichetIG":
                clazz = GuichetIG.class;
                break;
            default:
                throw new JsonIOException("type inconnu : " + type);
        }
        return gson.fromJson(data, clazz);
    }


}

