package Streams;

import javax.sound.midi.Soundbank;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class StreamBasicTerminalOps {

    public static void main(String[] args) {

        //collect(Collector) - converts the stream into collection (List,set,map)
        List<String> names = Arrays.asList("Sachin","Virat","Rahul","Shreyas");

        List<String> upper = names.stream()  //need to assign to a variable to print the respective collection. Otherwise, It'll simply ignore the result of terminal operation.
                                .map(String::toUpperCase)
                                .collect(Collectors.toList());
        System.out.println(upper);

        //forEach(consumer) - Processes each element.
        names  // can be converted to names.stream() as well
                .forEach(System.out::println);

        //reduce(BinaryOperator) - Combines all elements into a single value(Sum,Product,concatenation etc.)
        List<Integer> num= Arrays.asList(1,2,3,4,5,6);
        int sum= num.stream()
                .reduce(0, Integer::sum);// original code could be like this - .reduce(0,(a,b) -> a+b);

        System.out.println(sum);

        //Count - counts elements in a stream.
        long count= names.stream()
                .filter(n->n.startsWith("S"))
                .count();
        System.out.println(count);

        //anyMatch / allMatch / noneMatch - Check conditions on elements.
        boolean HasRahul=names.stream()
               // .anyMatch(n ->n.equals("Rahul"));
                .anyMatch(n ->n.equals("Rahul"));
        System.out.println(HasRahul);

        //findFirst()/finaAny() - Retrieve one element (Wrapped in Optional)
        Optional<String> opt= names.stream()
                                    .findFirst();
        System.out.println(opt.get());

        //min() /max() - finds the maximum or minimum of element.
        List<Integer> number= Arrays.asList(4,5,1,7);
        int min= number.stream()
                .min(Integer::compare)
                .get();
        System.out.println(min);

        int max=number.stream()
                .max(Integer::compare)
                .get();
        System.out.println(max);




    }

}
