package tp2;
public class CompteBancaire {
    private int numero;
    private String titulaire;
    private double solde;
    private double decouvertAutorise;

    private static int nbComptes = 0;
    private static double tauxInteretAnnuel = 0.03;

    public CompteBancaire() {
        nbComptes++;
        this.numero = nbComptes;
        this.titulaire = "Inconnu";
        this.solde = 0.0;
        this.decouvertAutorise = 0.0;
    }

    public CompteBancaire(String titulaire, double solde, double decouvertAutorise) {
        nbComptes++;
        this.numero = nbComptes;
        this.titulaire = titulaire;
        this.solde = solde;
        this.decouvertAutorise = decouvertAutorise;
    }

    public int getNumero() {
        return numero;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public void setTitulaire(String titulaire) {
        if (titulaire != null && !titulaire.trim().isEmpty()) {
            this.titulaire = titulaire;
        }
    }

    public double getSolde() {
        return solde;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public double getDecouvertAutorise() {
        return decouvertAutorise;
    }

    public void setDecouvertAutorise(double decouvertAutorise) {
        if (decouvertAutorise >= 0) {
            this.decouvertAutorise = decouvertAutorise;
        }
    }

    public void afficher() {
        System.out.println("Numero : " + numero);
        System.out.println("Titulaire : " + titulaire);
        System.out.println("Solde : " + solde + " MAD");
        System.out.println("Decouvert autorise : " + decouvertAutorise + " MAD");
        System.out.println("----------------------------");
    }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
        } else {
            System.out.println("Montant de depot invalide.");
        }
    }

    public void retirer(double montant) {
        if (montant > 0 && montant <= solde + decouvertAutorise) {
            solde -= montant;
        } else {
            System.out.println("Retrait refuse.");
        }
    }

    public void virementVers(CompteBancaire autre, double montant) {
        if (montant > 0 && montant <= solde + decouvertAutorise) {
            this.solde -= montant;
            autre.solde += montant;
        } else {
            System.out.println("Virement impossible : montant ou solde insuffisant.");
        }
    }

    public double calculerSoldeAvecInterets() {
        solde = solde + solde * tauxInteretAnnuel;
        return solde;
    }

    public double calculerSoldeAvecInterets(double bonus) {
        solde = solde + solde * (tauxInteretAnnuel + bonus);
        return solde;
    }

    public static int getNbComptes() {
        return nbComptes;
    }

    public static double getTauxInteretAnnuel() {
        return tauxInteretAnnuel;
    }

    public static void setTauxInteretAnnuel(double taux) {
        if (taux >= 0) {
            tauxInteretAnnuel = taux;
        }
    }
}