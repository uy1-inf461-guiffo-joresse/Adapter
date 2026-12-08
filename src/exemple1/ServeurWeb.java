package exemple1;

/** Client du cours : il ne connaît que l'interface Document. */
public class ServeurWeb {
    public void produire(Document document, String contenu) {
        document.setContenu(contenu);
        document.dessine();
        document.imprime();
    }
}
