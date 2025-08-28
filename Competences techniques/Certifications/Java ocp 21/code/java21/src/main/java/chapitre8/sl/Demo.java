package chapitre8.sl;

import chapitre8.sl.callingInstanceMethodeOnObject.StringStart;
import chapitre8.sl.functionalInterface.Tiger;
import chapitre8.sl.lambda.Animal;
import chapitre8.sl.lambda.CheckTrait;
import chapitre8.sl.methodeRef.Converter;
import chapitre8.sl.methodeRef.StringTwoParametersChecker;
import lombok.extern.java.Log;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;
@Log
public class Demo {
    public static void main(String[] args) {
        var demo = new Demo();
        /**List<Animal> animals = new ArrayList<>();
        animals.add(new Animal("Fish", false, true));
        animals.add(new Animal("fork", true, false));
        animals.add(new Animal("mamal", false, false));
        animals.add(new Animal("remal", true, true));
        animals.add(new Animal("rapal", false, true));
        animals.add(new Animal("ferie", true, false));
        animals.add(new Animal("boule", true, false));

        //demo.testLambasV1(animals,new CheckHopper());
        demo.print(animals, b->b.canSwim());
        demo.print(animals, Animal::canHop);
         **/
        // test functional interface

        //demo.testFunctionalInterface();

        //test methode reference
        //demo.testMethodeRef();
        //demo.testMethodeRef2("ceci est un test","e");
        //methode ref with two params
        //demo.testMethodeRef3("ceci est un test","c");
        //test supplier
       // demo.testSupplier();
        //test consumer
        demo.testConsumer();


    }


     void print(List<Animal> animals, CheckTrait check) {

        var filteranimal= animals.stream().filter(check::test).toList();
        List<Animal> filteranimals = List.of();

        System.out.println(filteranimal);
    }
// test functional interface
    void  testFunctionalInterface() {
        var tiger= new Tiger(400,"AfricaTiger");
        tiger.sprint();
    }
 // test methode reference
 void testMethodeRef(){
     Converter converter=Math::round;
     System.out.println(converter.customRound(10000.067));
    }
//
    void testMethodeRef2(String stringTest, String prefix){

        StringStart lamdaImpl= stringTest::startsWith;
        System.out.println(lamdaImpl.beginning(prefix));

    }

    // test two parameters  checker
    void testMethodeRef3(String stringTest,String prefix){
        StringTwoParametersChecker methodRef= (String::startsWith);
        System.out.println(methodRef.check(stringTest,prefix));
       // StringTwoParametersChecker lambdaChecker=(s,p)->s.startsWith(p);
    }
    void testSupplier(){
        Supplier<LocalDateTime> s1=  LocalDateTime::now;
        Supplier<LocalDateTime> s2= () -> LocalDateTime.now();
        System.out.println(s1.get());
        System.out.println(s2.get());
    }

    void testConsumer(){
        Consumer<String> s= log::info;
        s.accept("Hello in consumer");
    }
}




