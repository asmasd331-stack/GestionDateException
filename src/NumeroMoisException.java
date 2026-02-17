public class NumeroMoisException extends Exception {

    public NumeroMoisException() {
        super("Mois invalide : doit être entre 1 et 12");
    }
}