package chapitre7;

import chapitre7.nested.Home;
import chapitre7.record.Crane;
import chapitre7.record.Monkey;
import chapitre7.record.Person;
import chapitre7.record.Snake;
import chapitre7.sealed.Brout;
import chapitre7.sealed.Fish;
import chapitre7.sealed.Trout;

public class Demo {
     String testName="Demo";


    public static void main(String[] args) {
//        System.out.println("first call");
//        var firstCall = WithSeason.SPRING;
//        System.out.println("second call");
//        WithSeason.SPRING.prinVisit();
        var test=new Demo();
        test.testName+="Main ";
        var test2= new Person("John", "Smit");

        // test sealed with switch
        System.out.println(test.getType(new Trout()));

        //test record with compact constructor
        test.getCraneObject();

        //test record with switch
        Snake snake=new Snake(1234566676)    ;
        System.out.println(test.testSnake(snake));


        //test nested class
        var home= new Home();
        home.enterRoom();
        Home.Room room1= home.new Room();

        //test methode local class
        System.out.println(test.testLocalClass());
        System.out.println(test.testLocalClass());
        System.out.println(test.testLocalClass());
        System.out.println(test.testLocalClass());
        System.out.println(test.testLocalClass());
        System.out.println(test.testLocalClass());
        System.out.println(test.testLocalClass());


    }









// test sealed with switch
    public  String getType(Fish fish) {
        return switch (fish) {
            case Trout t -> "Trout Trout Trout Trout";
            case Brout b -> "Brout Brout Brout Brout";
        };





    }


    // test record with compact constructor
    public void getCraneObject(){
        var crane=new Crane(100, "mammal");
        System.out.println(crane);
    }

    //test record with pattern matching
    public void  testMonkey(){
        Object monkey=new Monkey("bernard", 4);
        if (monkey instanceof Monkey (String name, int age) ){
            System.out.println();

        }
    }
// test methode local class
    public String testLocalClass(){
          String METHODE_NAME="TEST_LOCAL_CLASS";
         // METHODE_NAME+="testLocalClass"; not effectively final inner the enclosing methode
         class MethodeIdentity {
             final String name;
             static int count;

             MethodeIdentity() {
                 this.name = METHODE_NAME+" "+testName;
                 count++;

             }

         }
         var identity= new MethodeIdentity();

         return identity.name+" "+MethodeIdentity.count;
    }

    //test record with switch
    public  String testSnake(Snake snake){
        return switch (snake){
            case Snake(Long l)-> "long value "+String.valueOf(l);
            case Snake(Integer i) when String.valueOf(i ).contains("2")-> "integer value contain 2 "+String.valueOf(i);
            case Snake(Integer i)-> "Integer value "+String.valueOf(i);
            case Snake(Double d)-> "Double value "+String.valueOf(d);
            case Snake(Float f)-> "Float value "+String.valueOf(f);
            case Snake(String s)-> "String value "+s;
            case Snake(Object o)->"value object " +String.valueOf(o);
        };
    }
}
