public class App {
    public static void main(String[] args) {
        Djur[] djurfalt = new Djur[5];

        djurfalt[0] = new Hund();
        djurfalt[1] = new Hund();
        djurfalt[2] = new Katt();
        djurfalt[3] = new Katt();
        djurfalt[4] = new Mus();

        for (Djur d : djurfalt) {
            IO.println(d.late());
        }

        IO.println("-----");

        for (Djur d : djurfalt) {
            if (d instanceof Hund) {
                ((Hund) d).spara("kanin");
            }
            else if (d instanceof Katt) {
                ((Katt) d).leka("darn-nystan");
            }
            else if (d instanceof Mus) {
                ((Mus) d).klattra();
            }
        }
        
    }
}
