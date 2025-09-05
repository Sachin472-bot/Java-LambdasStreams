package lambdas;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class LambdasBasicFuncInterfaces {

    public static void PredicateDemo(){

        //Simple Predicate

        Predicate<Integer> isEven = n -> n%2==0;
        System.out.println(isEven.test(10));
        System.out.println(isEven.test(11));

     //Predicate Chaining with Logical Operators - and() | or() | negate()

    Predicate<Integer> isGreaterThan=n->n>5;
    System.out.println(isEven.and(isGreaterThan).test(10));
    System.out.println(isEven.or(isGreaterThan).test(5));
    System.out.println(isEven.negate().test(5));
    }

    //Predicate with Streams (Filter)
    public static void PredicateDemo2(){
        List<Integer> testNum= Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Predicate<Integer> isOdd = n ->n%2==1;

        List<Integer> odds = testNum.stream()
                .filter(isOdd)
                .toList();
        System.out.println(odds);

    }


    public static void main(String[] args) {

        PredicateDemo();
    }
}
