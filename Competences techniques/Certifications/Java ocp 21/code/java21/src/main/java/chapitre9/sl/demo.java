package chapitre9.sl;

import chapitre9.sl.generics.Elephant;
import chapitre9.sl.generics.SizeLimitedCrate;
import chapitre9.sl.sorting.Country;
import chapitre9.sl.sorting.Rabbit;
import chapitre9.sl.sorting.Status;
import lombok.extern.java.Log;

import java.util.*;


@Log
public class demo {
    public static void main(String[] args) {
        var demo = new demo();
        //demo.testQueue();
        // demo.testList();
        // demo.testSet();
        //demo.testMap(new HashMap<>());
        // demo.testMap(new LinkedHashMap<>());
        //demo.testMap(new TreeMap<>());
        //demo.testSortingCountries();
        //demo.testGenerics();
        //demo.testSequencedCollection();
        demo.testMergeMap();
    }

    /**
     * test List
     */
    void testList() {
        var list = new LinkedList<String>(List.of("à", "b", "c", "é"));
        list.addLast("last element");
        list.addFirst("first element");
        list.forEach(System.out::println);
        list.removeFirst();
        list.removeLast();
        var listCopied = List.copyOf(list);
        //listCopied.addLast("last element on copied List");// unsupported operation
        list.addLast("last element after removal");
        System.out.println("After remove first and last element \n ----------------------------- copied list\n");
        listCopied.forEach(System.out::println);
        System.out.println("\n ----------------------------------- original list\n");
        list.forEach(System.out::println);

        // array as List
        List<Object> arrayAsList = Arrays.asList(listCopied.toArray());
        System.out.println("size or array list: \n " + arrayAsList.size());
        arrayAsList.replaceAll(x -> x.toString().toUpperCase());
        arrayAsList.forEach(System.out::println);

        // overloaded remove methode
        var integerList = new LinkedList<Integer>();
        integerList.add(1);
        integerList.add(2);
        integerList.add(3);

        integerList.removeFirst();
        integerList.remove(Integer.valueOf(2));
        integerList.forEach(System.out::println);

        //System.out.println(integerList.remove(Integer.valueOf(2)));// false
        //System.out.println(integerList.remove(2));// exception IndexOutOfBoundsException

        //converting List to array
        List<String> listToConvert = new ArrayList<>();
        listToConvert.add("elt1");
        listToConvert.add("elt2");
        listToConvert.add("elt3");
        String[] arrayFromList = listToConvert.toArray(new String[0]);
        listToConvert.clear();
        System.out.println(Arrays.toString(arrayFromList));
        System.out.println(listToConvert);


    }

    /**
     * test Set
     */
    void testSet() {
        HashSet<String> hashSet = new HashSet<>(Set.of("elt1", "elt2", "elt4", "elt3"));
        LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>(Set.of("elt1", "elt2", "elt4", "elt3"));
        Set<String> treeSet = new TreeSet<>(Set.of("elt3", "elt2", "elt1", "elt4"));

        // System.out.println(hashSet.add("elt2"));
        //System.out.println(hashSet.add("elt3"));

        System.out.println(hashSet);
        System.out.println(linkedHashSet);
        System.out.println(treeSet);

    }

    /**
     * test Map
     */
    void testMap(Map<String, String> map) {
        map.put("C", "elt3");
        map.put("A", "elt1");
        map.put("B", "elt2");

//        System.out.println(map.entrySet());// return et set of pair entries
//        System.out.println(map.keySet());// return et set of keys
//        System.out.println(map.values()); //return et collection of values
//        map.values().forEach(System.out::println);
//        map.keySet().forEach(System.out::println);
//        map.entrySet().forEach(System.out::println);

        map.merge("B", "test-merge", (oldValue, newValue) -> {
            return oldValue + newValue;
        });
        map.values().forEach(System.out::println);
    }

    /**
     * test Queue
     */
    void testQueue() {
        Queue<String> arrayQueue = new ArrayDeque<>();
        arrayQueue.add("elt1");
        arrayQueue.add("elt2");
        arrayQueue.add("elt3");
        arrayQueue.clear();
        //System.out.println(arrayQueue.element());// throw exception: NoSuchElementException if arrayQueue is Empty
        // System.out.println(arrayQueue.peek());// return null if arrayQueue is Empty
        // System.out.println(arrayQueue.poll());//retrieves the head element and remove it or return null if arrayQueue is Empty
        //System.out.println(arrayQueue.offer("elt4"));// add element
        // System.out.println(arrayQueue.remove());


//        Queue<String> queue=new LinkedList<>();
//        queue.offer("a");
//        queue.offer("b");
//        System.out.println("size: "+queue.size());
//        System.out.println("element: "+queue.peek());
//        System.out.println("size: "+queue.size());

        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);
        System.out.println("initial stack: " + stack);
        stack.poll();
        System.out.println("poll stack: " + stack);
        stack.pop();
        System.out.println("pop stack: " + stack);
    }

    /**
     * test sorting with comparable
     */
    void testSortingCountries() {
        List<Country> countries = new ArrayList<>();

        countries.add(new Country(3, "Germany", Status.ACTIF));
        countries.add(new Country(1, "Italy", Status.ACTIF));
        countries.add(new Country(0, "United States", Status.SUSPENDED));
        countries.add(new Country(4, "Russia", Status.SUSPENDED));
        countries.add(new Country(2, "France", Status.INACTIF));
        System.out.println("initial countries: " + countries);
        Collections.sort(countries);
        System.out.println("sorted countries by country inner comparator: " + countries);

        Comparator<Country> byNameIDAndStatus = Comparator.comparing(Country::id).thenComparing(Country::name).thenComparing(Country::compareTo);
        countries.sort(byNameIDAndStatus);
        System.out.println("sorted by Id, by Name And Status: " + countries);
    }

    /*
    test using treeSet
     */
    void testUsingYTreeSet() {
        Set<Country> countryTreeSet = new TreeSet<>();
        countryTreeSet.add(new Country(3, "Germany", Status.ACTIF));
        countryTreeSet.add(new Country(1, "Italy", Status.ACTIF));
        countryTreeSet.add(new Country(9, "United States", Status.SUSPENDED));


        Set<Rabbit> rabbitSet = new TreeSet<>(Comparator.comparing(Rabbit::name));
        rabbitSet.add(new Rabbit("elt1"));
        rabbitSet.add(new Rabbit("elt4"));
        rabbitSet.add(new Rabbit("elt3"));
        SequencedCollection<Country> sequencedSet = List.of();
    }


    /**
     * test  sequenced collections
     */
    void testSequencedCollection() {
        List<Country> list = new ArrayList<>(List.of(
                new Country(3, "Germany", Status.INACTIF),
                new Country(1, "Italy", Status.ACTIF),
                new Country(9, "United States", Status.SUSPENDED)
        ));
       Comparator<Country> comparator = Comparator.comparing(Country::status);
       list.sort(comparator);
       list.reversed().forEach(System.out::println);

       var listView=Collections.unmodifiableList(list);
        System.out.println(listView);
        list.addLast(new Country(4, "France", Status.ACTIF));
        //listView.addLast(new Country(5, "Belgium", Status.ACTIF));// unsupported operation exception
        System.out.println(listView);// adding on the original collection effect on the view
    }


    // test generics
    void testGenerics() {
        var elephant = new Elephant("elephant");
        SizeLimitedCrate<Elephant, Integer> sizeLimitCrateOfElephant = new SizeLimitedCrate<>(elephant, 50);
        System.out.println(sizeLimitCrateOfElephant.getContents());
    }

    /**
     * test merge map
     */
    void testMergeMap(){
        Map<Integer, String> integerIntegerMap = new HashMap<>();
        integerIntegerMap.put(1, "first value");
        integerIntegerMap.merge(1,"new value",(oldVal,newVal)->{return oldVal+" of "+newVal;});
        System.out.println(integerIntegerMap);
    }


}
