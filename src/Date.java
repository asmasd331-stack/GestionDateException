public class Date {

    private int jour;
    private int mois;
    private int annee;

    // constructeur par défaut
    public Date() {
        this.jour = 1;
        this.mois = 1;
        this.annee = 2000;
    }

    // constructeur avec paramètres
    public Date(int j, int m, int a)
            throws NombreJourException, NumeroMoisException {

        if (j < 1 || j > 31) {
            throw new NombreJourException();
        }

        if (m < 1 || m > 12) {
            throw new NumeroMoisException();
        }

        this.jour = j;
        this.mois = m;
        this.annee = a;
    }

    public String affichage() {
        return jour + "/" + mois + "/" + annee;
    }
}