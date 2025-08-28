package chapitre8.training;
@FunctionalInterface
public interface Sprint {
    default String sprint(String string){
        return string;
    }

    public  String toString();
    String sprint2(String string);
}
