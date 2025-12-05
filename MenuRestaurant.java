import java.util.ArrayList;

public class MenuRestaurant {
    private ArrayList<Plat> plats = new ArrayList<>();

    public void ajouterPlat(Plat p) {
        plats.add(p);
    }

    public void afficherMenu() {
        System.out.println("=== MENU DU RESTAURANT ===");
        for (int i = 0; i < plats.size(); i++) {
            System.out.println((i + 1) + ") " + plats.get(i));
        }
    }

    public Plat choisirPlat(int numero) {
        if (numero < 1 || numero > plats.size()) {
            return null;
        }
        return plats.get(numero - 1);
    }
}