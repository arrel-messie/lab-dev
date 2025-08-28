package chapitre8.sl.lambda;

public class CheckHopper implements CheckTrait {
    @Override
    public boolean test(Animal animal) {
            return animal.canHop();
    }
}
