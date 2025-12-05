import java.util.ArrayList;

public class Commande {
    private ArrayList<Plat> plats = new ArrayList<>();

    public void ajouterPlat(Plat p) {
        plats.add(p);
    }

    public double calculerTotal() {
        double total = 0;
        for (Plat p : plats) {
            total += p.getPrix();
        }
        return total;
    }

    public void afficherCommande() {
        System.out.println("=== COMMANDE ===");
        for (Plat p : plats) {
            System.out.println("- " + p.getNom() + ": " + p.getPrix() + " DH");
        }
        System.out.println("TOTAL : " + calculerTotal() + " DH");
    }
}