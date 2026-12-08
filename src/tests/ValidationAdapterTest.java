package tests;

import exemple1.ComposantPdf;
import exemple1.Document;
import exemple1.DocumentHtml;
import exemple1.DocumentPdf;

public class ValidationAdapterTest {
    private static final float EPS = 1e-4f;

    public static void main(String[] args) {
        verifierExemple1();
        verifierExemple2();
        verifierExemple3();
        System.out.println("Tous les tests du patron Adapter ont réussi.");
    }

    private static void verifierExemple1() {
        // Les deux documents sont interchangeables derrière l'interface Document
        Document[] docs = {new DocumentHtml(), new DocumentPdf()};
        for (Document d : docs) {
            assert d.setContenu("Facture") == 1 : "setContenu";
            assert d.dessine() == 1 : "dessine";
            assert d.imprime() == 1 : "imprime";
        }
        // Le composant PDF reste inchangé et utilisable seul
        assert new ComposantPdf().pdfFixeContenu("x") == 1 : "composant PDF";
    }

    private static void verifierExemple2() {
        exemple2_cours.Icarre carre = new exemple2_cours.Carre(10);
        assert egal(carre.aire(), 100f) && egal(carre.perimetre(), 40f) : "carré";
        exemple2_cours.Icarre rect = new exemple2_cours.AdaptRectangle(new exemple2_cours.Rectangle(12, 2));
        assert egal(rect.aire(), 24f) : "aire rectangle adapté";
        assert egal(rect.perimetre(), 28f) : "périmètre rectangle adapté";
    }

    private static void verifierExemple3() {
        exemple3_modifie.Icarre trap = new exemple3_modifie.AdaptTrapeze(new exemple3_modifie.Trapeze(10, 4, 4, 5, 5));
        assert egal(trap.aire(), 28f) : "aire trapèze : " + trap.aire();
        assert egal(trap.perimetre(), 24f) : "périmètre trapèze : " + trap.perimetre();
        // les formes de l'exemple 2 restent fonctionnelles dans la variante
        exemple3_modifie.Icarre rect = new exemple3_modifie.AdaptRectangle(new exemple3_modifie.Rectangle(12, 2));
        assert egal(rect.aire(), 24f) : "rectangle dans la variante";
        // trapèze rectangle : bases 8 et 5, hauteur 4, côtés 4 et 5
        exemple3_modifie.Icarre t2 = new exemple3_modifie.AdaptTrapeze(new exemple3_modifie.Trapeze(8, 5, 4, 4, 5));
        assert egal(t2.aire(), 26f) && egal(t2.perimetre(), 22f) : "second trapèze";
    }

    private static boolean egal(float a, float b) {
        return Math.abs(a - b) < EPS;
    }
}
