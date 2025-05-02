package twisk.outils;

public class FabriqueIdentifiant {
    private int noEtape = 0;
    private int noActivite = 0;
    private int noGuichet = 0;

    private int noPointDeControle = 0;
    private static FabriqueIdentifiant instance = new FabriqueIdentifiant() ;
    public static FabriqueIdentifiant getInstance() { return instance; }
    private FabriqueIdentifiant() {

    }

    public String getIdentifiantEtape(){
        String str = "etape"+noEtape;
        noEtape++;
        return str;
    }

    public String getNomActivite(){
        String str = "Activité"+noActivite;
        noActivite++;
        return str;
    }

    public String getNomGuichet() {
        String str = "Guichet"+noGuichet;
        noGuichet++;
        return str;
    }

    public String getIdentifiantPointDeControle(){
        String str = "PDC"+noPointDeControle;
        noPointDeControle++;
        return str;
    }


}
