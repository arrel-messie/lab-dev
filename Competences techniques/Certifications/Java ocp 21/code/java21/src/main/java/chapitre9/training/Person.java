package chapitre9.training;

public record Person (String name, int age) implements Comparable<Person> {
    @Override
    public int compareTo(Person o) {
        return 0;
    }
}
