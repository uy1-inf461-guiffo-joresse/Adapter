package exemple3_modifie;

public class AdaptRectangle implements Icarre {
    private Rectangle rect;

    public AdaptRectangle(Rectangle rect) {
        this.rect = rect;
    }

    @Override
    public float aire() {
        return rect.aire();
    }

    @Override
    public float perimetre() {
        return rect.perimetre();
    }
}