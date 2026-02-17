public class NombreJourException extends Exception {

    public NombreJourException() {
        super("Jour invalide : doit être entre 1 et 31");
    }
}