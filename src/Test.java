public class Test {

    public static void main(String[] args) {

        Date d = null;

        try {
            d = new Date(12, 20, 2024);
        }

        catch (NombreJourException e) {
            System.out.println("Erreur jour : " + e.getMessage());
        }

        catch (NumeroMoisException e) {
            System.out.println("Erreur mois : " + e.getMessage());
        }

        finally {
            if (d == null) {
                d = new Date(); // date par défaut
            }
        }

        System.out.println("Date finale : " + d.affichage());
    }
}