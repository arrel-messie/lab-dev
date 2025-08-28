package chapitre8.sl.lambda;

public class CheckSwimming implements CheckTrait {
    @Override
    public boolean test(Animal animal) {
        return animal.canSwim();
    }
}
