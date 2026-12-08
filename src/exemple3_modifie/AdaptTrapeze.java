package exemple3_modifie;

public class AdaptTrapeze implements Icarre {
    private Trapeze trapeze;

    public AdaptTrapeze(Trapeze trapeze) {
        this.trapeze = trapeze;
    }

    @Override
    public float aire() {
        return trapeze.aire();
    }

    @Override
    public float perimetre() {
        return trapeze.perimetre();
    }
}