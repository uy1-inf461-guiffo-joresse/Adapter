package exemple1;

public class DocumentHtml implements Document {
    private String contenu;

    @Override
    public int setContenu(String contenu) {
        this.contenu = contenu;
        return 1;
    }

    @Override
    public int dessine() {
        System.out.println("Dessin du document HTML : " + contenu);
        return 1;
    }

    @Override
    public int imprime() {
        System.out.println("Impression du document HTML : " + contenu);
        return 1;
    }
}