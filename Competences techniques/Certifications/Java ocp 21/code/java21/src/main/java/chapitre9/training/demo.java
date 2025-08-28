package chapitre9.training;

import java.util.*;

public class demo {
    public static void main(String[] args) {
        var demo = new demo();
//        var test= new ArrayList<String>();
//        test.ensureCapacity(200);
//        test.add("hello");
//        System.out.println(test);
//
//        var set= new HashSet<>();
//        set.add("hello");
//        System.out.println(set);
//        var list= List.of("hello","world");
        String[] els={"hello","world"};
        List<String>list1= new ArrayList<>();
        list1.add("hello");
       list1.set(1, "word");
       list1.toArray();

        System.out.println(list1.get(0));


//        System.out.println(els[0]);
//        List<String> arrayList1=new ArrayList<>(10);
        Set<Person> set1=new TreeSet<>();


    }

}
