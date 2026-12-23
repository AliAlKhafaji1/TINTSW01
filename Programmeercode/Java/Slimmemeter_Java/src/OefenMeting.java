public class OefenMeting {

    private float spanning;

    public OefenMeting(float spanning) {
        this.spanning = spanning;
    }

    public float getSpanning() {
        return spanning;
    }

    public void toonMeting() {
        System.out.println(spanning + " V");
    }
}