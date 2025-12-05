import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        MenuRestaurant menu = new MenuRestaurant();
        Scanner sc = new Scanner(System.in);

        
        menu.ajouterPlat(new Plat("Pizza Margherita", 45));
        menu.ajouterPlat(new Plat("Tacos Viande", 35));
        menu.ajouterPlat(new Plat("Pâtes Alfredo", 50));
        menu.ajouterPlat(new Plat("Burger Cheese", 40));
        menu.ajouterPlat(new Plat("Coca-Cola", 10));

        Commande commande = new Commande();

        int choix;
        do {
            menu.afficherMenu();
            System.out.print("Choisir un plat (0 pour terminer) : ");
            choix = sc.nextInt();

            if (choix != 0) {
                Plat p = menu.choisirPlat(choix);
                if (p != null) {
                    commande.ajouterPlat(p);
                    System.out.println("→ Ajouté : " + p.getNom());
                } else {
                    System.out.println("Numéro invalide !");
                }
            }

        } while (choix != 0);

        
        Facture facture = new Facture(commande);
        facture.imprimer();
    }
}