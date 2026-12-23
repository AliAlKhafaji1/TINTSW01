public class OOPTest {

    public static void main(String[] args) {

        OefenMeting meting1 = new OefenMeting(0.865f);

        OefenMeting meting2 = new OefenMeting(1.581f);

        OefenMeting meting3 = new OefenMeting(3.300f);

        System.out.println("OOP meetgegevens");
        System.out.println("----------------");

        meting1.toonMeting();
        meting2.toonMeting();
        meting3.toonMeting();
    }
}
