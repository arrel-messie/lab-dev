package chapitre7.record;

import chapitre7.Run;

public record Person(String firstName, String lastName) {
    public  Person{
        System.out.println(firstName + " " + lastName);

    }

}
