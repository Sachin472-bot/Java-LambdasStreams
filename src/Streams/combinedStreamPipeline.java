package Streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class combinedStreamPipeline {
    public static void main(String[] args) {
        List<Integer> nums= Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        List<Integer> result= nums.stream()
                .peek(n-> System.out.println("Original: " + n))
                .filter(n->n%2==0)
                .peek(n-> System.out.println("After Filter: " + n))
                .map(n->n*n)
                .peek(n-> System.out.println("After Map: " + n))
                .sorted((a,b) ->b-a)
                .peek(n-> System.out.println("After Sort : " + n))
                .limit(3)
                .peek(n-> System.out.println("After limit : " + n))
                .toList();
        System.out.println(result);
    }
}
