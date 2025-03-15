package twisk.monde;

public class SasEntree extends Activite{
    public SasEntree() {
        super("entrée");
    }

    public String toC(){
        StringBuilder str = new StringBuilder();
        str.append("entrer(").append(genererConstanteNumEtape()).append(");\n");
        str.append(super.toC());
        return str.toString();
    }

}
