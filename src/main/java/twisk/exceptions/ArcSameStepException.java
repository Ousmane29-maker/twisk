package twisk.exceptions;

public class ArcSameStepException extends TwiskException{

    public ArcSameStepException() {
        super("L'arc ne peut pas être créé entre des points de contrôle d'une même étape.");
    }
}
