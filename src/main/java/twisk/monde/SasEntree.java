package twisk.monde;

import javax.print.DocFlavor;

public class SasEntree extends Activite{
    public SasEntree() {
        super("entrée");
    }

    public String toC(){
        StringBuilder str = new StringBuilder();
        str.append("entree(").append(numEtape).append(");\n");
        str.append(super.toC());
        return str.toString();
    }

}
