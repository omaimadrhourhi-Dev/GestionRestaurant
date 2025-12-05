import java.time.LocalDateTime;

public class Facture {
    private Commande commande;

    public Facture(Commande commande) {
        this.commande = commande;
    }

    public void imprimer() {
        System.out.println("\n===== FACTURE =====");
        System.out.println("Date : " + LocalDateTime.now());
        commande.afficherCommande();
        System.out.println("====================\n");
    }
}