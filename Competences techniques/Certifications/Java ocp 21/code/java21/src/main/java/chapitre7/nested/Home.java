package chapitre7.nested;

import java.util.List;
import java.util.stream.Stream;

public class Home {
    private static String greeting= "Hello";
    public class Room{
        public List repeat =List.of(1,2,3,4);
        public void enter(){
            repeat.forEach(r->greet(r.toString()));
        }

    }
    public void  enterRoom(){
        Room room= new Room();
        room.enter();

    }
    private static void greet(String message){
        System.out.println(greeting+" "+message);
    }
}
