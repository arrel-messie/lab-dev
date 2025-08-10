package chapitre8;

import java.util.ArrayList;
import java.util.List;

public class Demo {
    public static void main(String[] args) {
        var demo = new Demo();
        List<Animal> animals = new ArrayList<>();
        animals.add(new Animal("Fish", false, true));
        animals.add(new Animal("fork", true, false));
        animals.add(new Animal("mamal", false, false));
        animals.add(new Animal("remal", true, true));
        animals.add(new Animal("rapal", false, true));
        animals.add(new Animal("ferie", true, false));
        animals.add(new Animal("boule", true, false));

        //demo.testLambasV1(animals,new CheckHopper());
        demo.print(animals, Animal::canSwim);
        demo.print(animals, Animal::canHop);

    }


    public void print(List<Animal> animals, CheckTrait check) {

        var filteranimal= animals.stream().filter(check::test).toList();
        List<Animal> filteranimals = List.of();

        System.out.println(filteranimal);


    }
}




