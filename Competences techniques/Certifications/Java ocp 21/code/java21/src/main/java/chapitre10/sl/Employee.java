package chapitre10.sl;

public record Employee(String name, int salary) implements Comparable<Employee> {
    @Override
    public int compareTo(Employee o) {
        return 0;
    }
}
