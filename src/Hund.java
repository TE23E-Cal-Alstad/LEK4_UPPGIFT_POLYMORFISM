public class Hund extends Djur{

    public Hund(){
        super (5, 20000);
    }

    @Override
    public String late(){
        return "voff voff";
    }

    public void spara (String bytet){
        IO.println("Spårar " + bytet);
    }

}
