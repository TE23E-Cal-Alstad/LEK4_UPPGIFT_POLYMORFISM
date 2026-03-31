public class Mus extends Djur{

    public Mus (){
        super (1, 5000);
    }

    @Override 
    public String late(){
        return "Piiiiipp";
    }

    public void klattra(){
        IO.println("Musen klättrar");
    }


}
