package chapitre10.sl;

import lombok.val;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

/**
 * working with stream api @code Demo
 * testing class
 */

public class Demo {
    public static void main(String[] args) {
        var demo = new Demo();
        //OptionalDouble optionalDouble = demo.testOptionals(9, 6, 4, 0, 34, 77, 99, 56, 1);

        // var stream=Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        // Optional.of(stream.min(Comparator.comparing(Integer::intValue))).ifPresent(opt-> System.out.println(opt.get()));


        // stream.findFirst().ifPresent(System.out::println);
        //System.out.println(stream.count());

        //demo.testStream();
        // demo.testingOptionals("no null element");
        //System.out.println("__________________________________________________________________");
        // demo.testingOptionals(null);
        //demo.testSkipAndLimit();
        //demo.testMap();
        //demo.testPipeLineOPeration();
        //demo.testPrimitiveStream();
        //demo.testPipelinesOperations();
        //demo.testCollectorsToMap();
        //demo.testGrouping();
        demo.testTeeingCollectors();


    }

    /**
     * testing optionals
     */
    OptionalDouble testOptionals(int... notes) {

        if (notes.length == 0) return OptionalDouble.empty();
        return Arrays.stream(notes).average();

    }

    void testingOptionals() {
        Optional<Double> opt = Optional.of(Math.max(21.5, 67));
        opt.ifPresent(System.out::println);
    }

    void testingOptionals(String el) {

        Optional<String> opt = Optional.ofNullable(el);
        opt.ifPresentOrElse(System.out::println, () -> {
            //throw new IllegalArgumentException("not null element");
        });
        String elementIsNull = opt.orElse("element is null");
        System.out.println(elementIsNull + " in orElse");

        String oredElseGet = opt.orElseGet(() -> LocalDateTime.now().toString());
        System.out.println(oredElseGet);

    }

    /**
     * testing streams
     */
    void testStream() {

        var list = List.of("a", "b", "c", "d", "e", "f", "g", "h");
        Stream<String> streamFromList = list.stream();

        Stream<String> streamFromListParallel = list.parallelStream();
        Stream<LocalDateTime> randoms = Stream.generate(LocalDateTime::now);
        Stream<Integer> oddNumber = Stream.iterate(new int[]{0, 1}, t -> new int[]{t[1], t[0] + t[1]}).limit(10).map(t -> t[0]);

        System.out.println(randoms.findAny().orElseGet(() -> LocalDateTime.of(12, 2, 2, 2, 2)));
        // System.out.println(streamFromList.max(Comparator.reverseOrder()).orElse(""));
        streamFromList.reduce((a, b) -> a.toUpperCase(Locale.ROOT) + b.toLowerCase(Locale.ROOT)).ifPresent(System.out::println);
        Stream<Integer> intStream = Stream.of(1, 2, 3, 4, 5);
        // intStream.reduce((a,b)->a*b).ifPresent(System.out::println);

        //custom collector
        /*Map<Integer,Integer> mapSet = intStream.collect(
                HashMap::new,
                (x,y)-> {
                    var p=1;
                    x.put(p+y^2,y);

                },
                HashMap::putAll

        );*/
        List<Integer> integerLinkedList = intStream.collect(Collectors.toList());


        System.out.println(integerLinkedList);

    }


    void testSkipAndLimit() {
        Stream<Integer> s = Stream.iterate(1, i -> i + 1);
        Stream<Double> s1 = Stream.generate(Math::random);
        Stream<Double> limit = s1.skip(6).limit(11);
        System.out.println("---------------------------------");
        limit.forEach(System.out::println);
        System.out.println("---------------------------------");
        Stream<String> s2 = Stream.of("a", "b", "c", "d", "e", "f", "g", "h");
        s2.skip(5).limit(2).forEach(System.out::println);
        System.out.println("---------------------------------");
        s.skip(5).limit(10).forEach(System.out::println);
        System.out.println("---------------------------------");
    }

    void testMap() {
        Stream<Integer> s = Stream.iterate(1, (i) -> i < 12, i -> i + 1);
//        Stream<HashMap<Object, Object>> hashMapStream = s.map(i -> {
//            var map = new HashMap<>();
//            map.put("a", i);
//            map.put("b", i + 1);
//            map.put("c", i * 2);
//            return map;
//        });
        s.sorted(Integer::compare).peek(System.out::println).map(i -> {
            System.out.println("outer peek operation");
            var map = new HashMap<>();
            map.put("a", i);
            map.put("b", i + 1);
            map.put("c", i * 2);
            return map;
        }).forEach(System.out::println);

    }


    /**
     * test pipeline operation
     */
    void testPipeLineOPeration() {
        List<String> list = Arrays.asList("Ki m", "Me s", "Ar r", "Nobis", "E  lka", "Pe rgo re", "Xoxir", " Gib our", "a", "gr");
        Stream<String> stream = list.stream();
        stream.peek(n -> System.out.println("____________________ \n first  peek: \n" + n)).filter(n -> n.length() > 3).peek(n -> System.out.println("____________________ \n second  peek: \n" + n)).map(n -> n.toUpperCase().replaceAll("\\s+", "")).peek(n -> System.out.println("____________________ \n third  peek: \n" + n)).sorted((x, y) -> y.length() - (x.length())).peek(n -> System.out.println("____________________ \n forth  peek: \n" + n)).limit(4).peek(n -> System.out.println("____________________ \n fith  peek: \n" + n)).sorted().peek(n -> System.out.println("____________________ \n sixth  peek: \n" + n)).forEach(n -> System.out.println("end: \n" + n));

    }

    /**
     * test primitive stream
     */
    void testPrimitiveStream() {
        Stream<Integer> s = Stream.iterate(1, i -> i * 3 ^ 5);
        IntStream intStream = s.limit(5).mapToInt(Integer::intValue);
        s.mapToDouble(Integer::doubleValue).forEach(System.out::println);
        //System.out.println(intStream.max());
        //System.out.println(intStream.average());
        //System.out.println(intStream.min());
        System.out.println(intStream.summaryStatistics());
        Random test = new Random();
        test.ints(3, 4, 9).forEach(System.out::println);
        val integers = new ArrayList<Integer>(List.of(3, 4, 9));


    }

    /**
     * test pipelines operations
     */
    void testPipelinesOperations() {
        var startedTime = LocalDateTime.now();
        List<String> arrayslist = new ArrayList<>(List.of("a", "b", "c", "d", "e", "f", "g", "h"));
        while (startedTime.plusSeconds(1).isBefore(LocalDateTime.now())) {
            arrayslist.add(startedTime.plusMinutes(1).toString());
            Stream<String> stream = arrayslist.stream().peek(System.out::println);
            Map<Boolean, List<String>> booleanListMap = stream.collect(Collectors.partitioningBy(n -> n.length() > 3));
            List<String> datesStrings = booleanListMap.get(true);
            List<String> simplesStrings = booleanListMap.get(false);
            System.out.println(booleanListMap);

        }
    }

    /**
     * test collectors. toMap
     */
    void testCollectorsToMap(){
        List<String> list = Arrays.asList("arrel", "percy", "messie", "kimbembe", "eliott", "suzane", "albert", "juvet");
        TreeMap<Integer, String> collected = list.stream().collect(Collectors.toMap(
                String::length,
                val -> val,
                (a, b) -> "["+a + ";" + b+"]",
                TreeMap::new
        ));
        System.out.println(collected);
    }


    /**
     * test grouping
     */
    void testGrouping(){
        List<String> list = Arrays.asList("arrel", "percy", "messie", "kimbembe", "eliott", "suzane", "albert", "juvet");
        Map<Integer, List<String>> collected = list.stream().collect(Collectors.groupingBy(
                String::length,
                TreeMap::new,
                Collectors.toList()));

        System.out.println(collected);

    }
    /**
     * test teeing collector
     */
    void testTeeingCollectors(){
        List<Employee> employees = List.of(
                new Employee("Alice", 50000),
                new Employee("Bob", 60000),
                new Employee("Charlie", 70000)
        );
        Map<String, Employee> result = employees.stream()
                .collect(Collectors.teeing(
                        Collectors.maxBy(Comparator.comparing(Employee::salary)),
                        Collectors.minBy(Comparator.comparing(Employee::salary)),
                        (max, min) -> {
                            Map<String, Employee> map = new HashMap<>();
                            map.put("MAX", max.orElse(null));
                            map.put("MIN", min.orElse(null));
                            return map;
                        }
                ));
        System.out.println(result);


    }


}
