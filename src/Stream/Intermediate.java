package Stream;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Intermediate {
    public static void main(String[] args) {

        List<Integer> numList = Arrays.asList(44,55,88,99,66,22,11,44,99);
        List<Integer> numList1 = Arrays.asList(22,11,44,99,null,null);
        String str = "India is my country and i love my country";
        List<String> names = Arrays.asList("Rahul","Rajesh","Adam");
        Map<String,String> emp = new HashMap<>();
        emp.put("Rahul","Sales");
        emp.put("Rajesh","HR");
        emp.put("Rohan","Sales");
        List<List<String>> mobiles = Arrays.asList(
                Arrays.asList("Samsung: ","Note 10", "S25", "S25 FE"),
                Arrays.asList("Apple: ","iPhone 11", "iPhone 12", "iPhone 15")
        );

        //1. How do you find the sum of a list of integers using streams?
        System.out.println(numList.stream().reduce(Integer::sum).get());

        //2. How do you find the maximum and minimum values in a stream?
        System.out.println(numList.stream().min((x , y) -> x -y).get());
        System.out.println(numList.stream().max((x , y) -> x - y).get());

        //3. How do you find the average of numbers in a list using streams?
        System.out.println(numList.stream().mapToDouble(Integer::intValue).average().orElse(0.0));

        //4. How do you concatenate multiple lists into a single stream?
        Stream<Object> intStream = Stream.concat(numList.stream(), str.lines());
        intStream.forEach(System.out::println);

        //5. How do you group a list of numbers into even and odd using streams?
        System.out.println(numList.stream().collect(Collectors.groupingBy(x -> x % 2 == 0)));
//        System.out.println(numList.stream().collect(Collectors.partitioningBy(x -> x % 2 == 0)));

        //6. How do you group a list of employees by department using streams?
        System.out.println(emp.entrySet().stream().collect(Collectors.groupingBy(
                Map.Entry::getValue,
                Collectors.mapping(Map.Entry::getKey, Collectors.toList())
        )));

        //7. How do you find the second highest number in a list using streams?
        List<Integer> list = numList.stream().sorted().toList();
        System.out.println(list);
        System.out.println(list.get(numList.size() - 2));

        //8. How do you partition a list of numbers into two groups: greater than 10 and less than 10?
        System.out.println(numList.stream().sorted().collect(Collectors.partitioningBy(x -> x < 56)));

        //9. How do you count occurrences of each word in a list using streams?
        System.out.println("How do you count occurrences of each word in a list using streams?");
        System.out.println(Arrays.stream(str.split(" ")).collect(Collectors.toMap((k) -> k, (v) -> 1, (x, y) -> x + y)));

        //10.How do you remove null values from a list using streams?
        System.out.println(numList1.stream().filter(Objects::nonNull).toList());

        //11.How do you concatenate all strings in a list into a single string using streams?
        System.out.println(String.join(" ", names));

        //12.How do you flatten a list of lists into a single list using streams?
        System.out.println(mobiles.stream().flatMap(x -> x.stream().map(String::toUpperCase)).toList());

        //13.How do you find duplicate elements in a list using streams?
        System.out.println(numList.stream().filter(x -> Collections.frequency(numList, x) > 1).collect(Collectors.toSet()));

        //14.How do you get the top 3 highest numbers from a list using streams?
        System.out.println(numList.stream().sorted().skip(numList.size() - 3).toList());

        //15.How do you convert a list of strings into a map of string-length pairs?
        System.out.println(names.stream().collect(Collectors.toMap(String::toUpperCase, String::length)));

        //16.How do you find the longest word in a list using streams?
//        System.out.println(names.stream().);
    }
}
