package tp2;
public class TestBanque {
    public static void main(String[] args) {
        Banque b = new Banque("MarocBank", 1500);

        CompteBancaire c1 = new CompteBancaire("Ahmed", 5000, 1000);
        CompteBancaire c2 = new CompteBancaire("Sara", 3000, 500);
        CompteBancaire c3 = new CompteBancaire("Youssef", 2000, 700);

        b.ajouterCompte(c1);
        b.ajouterCompte(c2);
        b.ajouterCompte(c3);

        c1.deposer(1000);
        c1.retirer(2000);
        c2.virementVers(c3, 1000);

        b.afficherTous();

        System.out.println("Solde c2 avec interets : " + c2.calculerSoldeAvecInterets());
        System.out.println("Solde c2 avec bonus : " + c2.calculerSoldeAvecInterets(0.015));

        System.out.println("Nombre total de comptes : " + CompteBancaire.getNbComptes());
        System.out.println("Taux d'interet annuel : " + CompteBancaire.getTauxInteretAnnuel());
    }
}