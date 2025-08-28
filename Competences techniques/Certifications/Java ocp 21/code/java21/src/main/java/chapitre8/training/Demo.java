package chapitre8.training;

import lombok.extern.java.Log;


@Log
public class Demo {
    public static void main(String[] args) {
        var demo = new Demo();
//        Converter converter= Math::round;
//       var test= converter.round(1.0);
//       List<String> stringList= List.of("test1","test2","test3");
//       //stringList.forEach(System.out::println);
//        stringList.forEach(s -> {
//            System.out.println(s);
//            log.info("test");
//
//        });
        demo.testMTDRefOnObj("Mercredi", "m");

    }


    // test calling methode reference on Object

    void testMTDRefOnObj(String wordTest, String prefix) {

        StringStart  stringStart = String::startsWith;
        var message= "log message: " + stringStart.beginningCheck(wordTest, prefix);
        log.info(message);
    }

}
