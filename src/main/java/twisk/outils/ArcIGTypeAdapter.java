package twisk.outils;

import com.google.gson.*;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import twisk.mondeIG.ArcIG;
import twisk.mondeIG.LigneDroiteIG;
import twisk.mondeIG.CourbeIG;

import java.io.IOException;

public class ArcIGTypeAdapter extends TypeAdapter<ArcIG> {

    private final Gson gson = new Gson();

    @Override
    public void write(JsonWriter out, ArcIG value) throws IOException {
        out.beginObject();
        out.name("type").value(value.getClass().getSimpleName());
        out.name("data");
        gson.toJson(value, value.getClass(), out);
        out.endObject();
    }

    @Override
    public ArcIG read(JsonReader in) throws IOException {
        JsonObject jsonObject = JsonParser.parseReader(in).getAsJsonObject();
        String type = jsonObject.get("type").getAsString();
        JsonElement data = jsonObject.get("data");

        switch (type) {
            case "LigneDroiteIG":
                return gson.fromJson(data, LigneDroiteIG.class);
            case "CourbeIG":
                return gson.fromJson(data, CourbeIG.class);
            default:
                throw new JsonParseException("Type d'arc inconnu : " + type);
        }
    }
}
