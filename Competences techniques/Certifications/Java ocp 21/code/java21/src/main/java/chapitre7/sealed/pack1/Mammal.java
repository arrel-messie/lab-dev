package chapitre7.sealed.pack1;

public sealed class Mammal permits Mammal.Person1 {
    final class Person1 extends Mammal {

    }
}


