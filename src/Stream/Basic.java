package Stream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class Basic {
    public static void main(String[] args) {
        //1. How do you create a stream from a list of integers?
        List<Integer> l1 = Arrays.asList(1,2,3,5,4,12,14,11,13,8,9,1,2,12);
        System.out.println(l1.stream().sorted().toList());

        //2. How do you convert a stream back to a list?
        //same as 1.

        //3. How do you find the count of elements in a stream?
        System.out.println(l1.stream().count());

        //4. How do you filter even numbers from a list using streams?
        System.out.println(l1.stream().filter(x -> x % 2 == 0).toList());

        //5. How do you transform a list of strings to uppercase using streams?
        List<String> s1 = Arrays.asList("Rahul","Luffy","Zoro","Sanji");
        System.out.println(s1.stream().map(String::toUpperCase).toList());

        //6. How do you sort a list of numbers using streams?
        System.out.println(l1.stream().sorted().toList());

        //7. How do you limit a stream to the first 5 elements?
        System.out.println(l1.stream().sorted().limit(5).toList());

        //8. How do you skip the first 3 elements in a stream?
        System.out.println(l1.stream().sorted().skip(3).toList());

        //9. How do you find the first element of a stream?
        System.out.println(l1.stream().findFirst().get());

        //10.How do you check if all elements in a stream match a given condition?
        System.out.println(l1.stream().allMatch(x -> x > 0));

        //11.How do you check if any element in a stream matches a given condition?
        System.out.println(l1.stream().anyMatch(x -> x <100));

        //12.How do you remove duplicate elements from a list using streams?
        System.out.println(l1.stream().distinct().toList());

        //13.How do you collect elements from a stream into a Set?
        System.out.println(new HashSet<>(l1));

        //14.How do you generate an infinite stream of random numbers?
        Stream.iterate(1, x -> x + 1).limit(10);

        //15. How do you create a stream from an array?
        int[] arr = {11,22,33,44,55};
        IntStream stream = Arrays.stream(arr);
        System.out.println(stream.boxed().toList());
    }
}
