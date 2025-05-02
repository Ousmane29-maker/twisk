package twisk.exceptions;

public class TempsException extends TwiskException {
    public TempsException() {
        super("Assurez-vous que 0 < écartTemps < temps < 100.");
    }
}
