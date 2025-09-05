package Streams;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class StreamsBasicIntermediateOps {

    public static void main(String[] args) {

        //Filter(predicate) Example - Keeps only Elements that satisfy a condition.
        List<Integer> numbers= Arrays.asList(10,15,20,25,30,45,50);
        numbers.stream()
                .filter(n->n%2==0) //has the condition to be fulfilled
                .forEach(System.out::println);

        //Map(function) - Transforms each element into another form.
        List<String> names= Arrays.asList("Sachin","Sharma","Shah","Sharma");
        names.stream()
                .map(String::toUpperCase)  // converting the String type "names" to uppercase.
                .forEach(System.out::println);

        //flatMap(Function) - Flattens nested structures such as nested lists or arrays.
        List<List<String>> nested= Arrays.asList(
                Arrays.asList("Sachin","Sharma"),
                Arrays.asList("Shah","Sharma"));
        nested.stream()
                .flatMap(Collection::stream)//replaced lambda with method reference here. Original code would be like : .flatMap(list -> list.stream())
                .forEach(System.out::println);

        //distinct()  - removes duplicates
        List<String> duplicates= Arrays.asList("Sachin","Sharma","Shah","Sharma");
        duplicates.stream()
                .distinct()
                .forEach(System.out::println);

        //sorted() /Sorted(Comparator) - Sorts the stream.
        List<String> fruits= Arrays.asList("Mango","Apple","Banana","Orange");
        fruits.stream()
                .sorted()               //natural order of sorting
                .forEach(System.out::println);

        fruits.stream()
                .sorted((a,b) -> b.compareTo(a))    //sorting with comparator in descending order.
                .forEach(System.out::println);

        //limit(n) - Keeps only the first n elements.
        fruits.stream()
                .sorted()
                .limit(2)
                .forEach(System.out::println);

        //skip(n) - skips first n elements.
        fruits.stream()
                .skip(2)
                .forEach(System.out::println);

        //peek(Consumer) - for Debugging | let you look at the elements without modifying them.

        List<Integer> evans=numbers.stream()
                .peek(n -> System.out.println("Before Filter: " + n))
                .filter(n -> n%2==0)
                .peek(n -> System.out.println("After Filter: " + n))
                .toList();
        System.out.println("collected List: " + evans);

    }


}
