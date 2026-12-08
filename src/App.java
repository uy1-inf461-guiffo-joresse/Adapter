public class App {
    public static void main(String[] args) {
        // 1. EXEMPLE 1 : ServeurWeb (HTML et PDF)
        System.out.println("=== EXEMPLE 1 : DOCUMENTS HTML & PDF ===");
        exemple1.ServeurWeb serveur = new exemple1.ServeurWeb();
        serveur.produire(new exemple1.DocumentHtml(), "Facture véhicule #01");
        serveur.produire(new exemple1.DocumentPdf(), "Bon de livraison #02");

        // 2. EXEMPLE 2 (Cours) : Carré et Rectangle
        System.out.println("\n=== EXEMPLE 2 (COURS) : CARRE & RECTANGLE ===");
        exemple2_cours.Icarre carre = new exemple2_cours.Carre(10);
        System.out.println("Carré -> Aire : " + carre.aire() + " | Périmètre : " + carre.perimetre());

        exemple2_cours.Icarre rectAdapte = new exemple2_cours.AdaptRectangle(
            new exemple2_cours.Rectangle(12, 2)
        );
        System.out.println("Rectangle -> Aire : " + rectAdapte.aire() + " | Périmètre : " + rectAdapte.perimetre());

        // 3. EXEMPLE 3 (Modifié) : Ajout du Trapèze
        System.out.println("\n=== EXEMPLE 3 (MODIFIE) : AJOUT DU TRAPEZE ===");
        exemple3_modifie.Icarre trapezeAdapte = new exemple3_modifie.AdaptTrapeze(
            new exemple3_modifie.Trapeze(10, 4, 4, 5, 5)
        );
        System.out.println("Trapèze -> Aire : " + trapezeAdapte.aire() + " | Périmètre : " + trapezeAdapte.perimetre());

        // Le programme manipule indifféremment les trois formes via Icarre
        exemple3_modifie.Icarre[] formes = {
            new exemple3_modifie.Carre(10),
            new exemple3_modifie.AdaptRectangle(new exemple3_modifie.Rectangle(12, 2)),
            trapezeAdapte
        };
        float total = 0;
        for (exemple3_modifie.Icarre f : formes) {
            total += f.aire();
        }
        System.out.println("Aire totale des trois formes : " + total);
    }
}