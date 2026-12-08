package exemple2_cours;

public class Rectangle {
    public float longueur;
    public float largeur;

    public Rectangle(float longueur, float largeur) {
        this.longueur = longueur;
        this.largeur = largeur;
    }

    public float aire() {
        return longueur * largeur;
    }

    public float perimetre() {
        return (longueur + largeur) * 2;
    }
}