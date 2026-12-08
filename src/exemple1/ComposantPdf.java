package exemple1;

public class ComposantPdf {
    private String contenu;

    public int pdfFixeContenu(String contenu) {
        this.contenu = contenu;
        return 1;
    }

    public int pdfPrepareAffichage() {
        System.out.println("Affichage PDF : Début");
        return 1;
    }

    public int pdfRafraichir() {
        System.out.println("Affichage PDF : Contenu -> " + contenu);
        return 1;
    }

    public int pdfTermineAffichage() {
        System.out.println("Affichage PDF : Fin");
        return 1;
    }

    public int pdfEnvoieImprimante() {
        System.out.println("Impression PDF : " + contenu);
        return 1;
    }
}