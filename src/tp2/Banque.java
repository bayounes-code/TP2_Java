package tp2;
public class Banque {
    private String nom;
    private CompteBancaire[] comptes;
    private int nbActuels;

    public Banque(String nom, int capaciteMax) {
        this.nom = nom;
        this.comptes = new CompteBancaire[capaciteMax];
        this.nbActuels = 0;
    }

    public void ajouterCompte(CompteBancaire c) {
        if (nbActuels < comptes.length) {
            comptes[nbActuels] = c;
            nbActuels++;
        } else {
            System.out.println("La banque est pleine.");
        }
    }

    public void afficherTous() {
        System.out.println("Banque : " + nom);
        for (int i = 0; i < nbActuels; i++) {
            comptes[i].afficher();
        }
    }
}