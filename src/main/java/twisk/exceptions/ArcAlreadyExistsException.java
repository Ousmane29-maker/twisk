package twisk.exceptions;

public class ArcAlreadyExistsException extends TwiskException{
    public ArcAlreadyExistsException() {
        super("Un arc existe déjà entre ces deux étapes.");
    }
}
