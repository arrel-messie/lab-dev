package chapitre9.sl.sorting;


public record Country(int id, String name, Status status) implements Comparable<Country> {
    @Override
    public int compareTo(Country o) {
       // return Integer.compare(o.id, id);// comparison implementation delegate to integer implementation comparator
        //return status().compareTo(o.status());// delegate to abstract enum comparator.
        return status.comparator.compare(status,o.status) ;// using functional custom comparator

    }

}
