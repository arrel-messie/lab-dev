package heritage;

public class Eleve extends Person {
    public Eleve() {
        System.out.println("Eleve constructor");
    }
    protected CharSequence setName(String name){
        System.out.println("Eleve setName");
        return "";
    }

}
