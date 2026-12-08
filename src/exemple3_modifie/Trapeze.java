package exemple3_modifie;

public class Trapeze {
    public float gBase;
    public float pBase;
    public float hauteur;
    public float cote1;
    public float cote2;

    public Trapeze(float gBase, float pBase, float hauteur, float cote1, float cote2) {
        this.gBase = gBase;
        this.pBase = pBase;
        this.hauteur = hauteur;
        this.cote1 = cote1;
        this.cote2 = cote2;
    }

    public float aire() {
        return ((gBase + pBase) * hauteur) / 2.0f;
    }

    public float perimetre() {
        return gBase + pBase + cote1 + cote2;
    }
}