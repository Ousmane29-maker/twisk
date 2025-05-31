package twisk.outils;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import twisk.mondeIG.ArcIG;
import twisk.mondeIG.EtapeIG;
import twisk.mondeIG.MondeIG;
import twisk.mondeIG.PointDeControleIG;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/**
 * Pour la sauvegarde à cause de la HashMap, il faut utiliser un Adapter.
 */
public class MondeIGTypeAdapter implements JsonDeserializer<MondeIG>, JsonSerializer<MondeIG> {

    @Override
    public JsonElement serialize(MondeIG src, Type typeOfSrc, JsonSerializationContext context) {
        JsonObject jsonObject = new JsonObject();
        JsonObject etapesJson = new JsonObject();
        for (Map.Entry<String, EtapeIG> entry : src.getEtapes().entrySet()) {
            etapesJson.add(entry.getKey(), context.serialize(entry.getValue(), EtapeIG.class));
        }
        jsonObject.add("etapes", etapesJson);
        JsonArray arcsJson = new JsonArray();
        for (ArcIG arc : src.getArcs()) {
            arcsJson.add(context.serialize(arc, ArcIG.class));
        }
        jsonObject.add("arcs", arcsJson);

        jsonObject.add("pointCliques", context.serialize(src.getPointCliques()));
        jsonObject.add("etapesSelectionnees", context.serialize(src.getEtapesSelectionnees()));
        jsonObject.addProperty("isRunning", src.isRunning());
        jsonObject.add("pdcDepart", context.serialize(src.getPdcDepart()));
        jsonObject.addProperty("style", src.getStyle());
        jsonObject.addProperty("isCharge", src.isCharge());
        jsonObject.addProperty("nom", src.getNom());
        return jsonObject;
    }

    @Override
    public MondeIG deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject jsonObject = json.getAsJsonObject();
        MondeIG mondeIG = new MondeIG();

        Type etapesType = new TypeToken<HashMap<String, EtapeIG>>() {}.getType();
        if (jsonObject.has("etapes") && !jsonObject.get("etapes").isJsonNull()) {
            HashMap<String, EtapeIG> etapes = context.deserialize(jsonObject.get("etapes"), etapesType);
            mondeIG.setEtapes(etapes != null ? etapes : new HashMap<>());
        }

        Type arcsType = new TypeToken<ArrayList<ArcIG>>() {}.getType();
        if (jsonObject.has("arcs") && !jsonObject.get("arcs").isJsonNull()) {
            ArrayList<ArcIG> arcs = context.deserialize(jsonObject.get("arcs"), arcsType);
            mondeIG.setArcs(arcs != null ? arcs : new ArrayList<>());
        }

        if (jsonObject.has("etapesSelectionnees") && !jsonObject.get("etapesSelectionnees").isJsonNull()) {
            Type listEtapeType = new TypeToken<ArrayList<EtapeIG>>() {}.getType();
            ArrayList<EtapeIG> etapesSelectionnees = context.deserialize(jsonObject.get("etapesSelectionnees"), listEtapeType);
            mondeIG.setEtapesSelectionnees(etapesSelectionnees);
        }


        if (jsonObject.has("pointCliques") && !jsonObject.get("pointCliques").isJsonNull()) {
            Type listDoubleType = new TypeToken<ArrayList<Double>>() {}.getType();
            ArrayList<Double> pointCliques = context.deserialize(jsonObject.get("pointCliques"), listDoubleType);
            mondeIG.setPointCliques(pointCliques);
        }

        if (jsonObject.has("pdcDepart") && !jsonObject.get("pdcDepart").isJsonNull()) {
            PointDeControleIG pdc = context.deserialize(jsonObject.get("pdcDepart"), PointDeControleIG.class);
            mondeIG.setPdcDepart(pdc);
        }

        if (jsonObject.has("isRunning") && !jsonObject.get("isRunning").isJsonNull()) {
            mondeIG.setRunning(jsonObject.get("isRunning").getAsBoolean());
        }

        if (jsonObject.has("arcsSelectionnes") && !jsonObject.get("arcsSelectionnes").isJsonNull()) {
            Type arcListType = new TypeToken<ArrayList<ArcIG>>() {}.getType();
            ArrayList<ArcIG> arcsSelectionnes = context.deserialize(jsonObject.get("arcsSelectionnes"), arcListType);
            mondeIG.setArcsSelectionnes(arcsSelectionnes);
        }

        if (jsonObject.has("style") && !jsonObject.get("style").isJsonNull()) {
            mondeIG.setStyle(jsonObject.get("style").getAsInt());
        }

        if (jsonObject.has("isCharge") && !jsonObject.get("isCharge").isJsonNull()) {
            mondeIG.setCharge(jsonObject.get("isCharge").getAsBoolean());
        }

        if (jsonObject.has("nom") && !jsonObject.get("nom").isJsonNull()) {
            mondeIG.setNom(jsonObject.get("nom").getAsString());
        }


        return mondeIG;
    }
}


