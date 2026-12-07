package String;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindDuplicateCharactersInSting {

    public static void main(String[] args) {


        String str = "Programming";

//        str.chars().mapToObj(c -> (char)c)
//                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
//                .entrySet()
//                .stream()
//                .filter(e -> e.getValue() > 1)
//                .forEach(System.out::println);

//        Set<Character> characterSet = new HashSet<>();

//        str.chars().mapToObj(c -> (char) c)
//                .filter(c -> !characterSet.add(c))
//                .forEach(System.out::println);

//        String result = str.chars().mapToObj(c -> (char) c)
//                .filter(characterSet::add)
//                .map(String::valueOf)
//                .collect(Collectors.joining());

//        System.out.println(result);

        Set<Character> seen = new HashSet<>();
        Set<Character> duplicates = new LinkedHashSet<>();

        String uniqueString = str.chars()
                .mapToObj(c -> (char) c)
                .filter(ch -> {
                    if (seen.add(ch)) {
                        return true;        // First occurrence -> keep
                    } else {
                        duplicates.add(ch); // Duplicate -> store
                        return false;       // Remove from result
                    }
                })
                .map(String::valueOf)
                .collect(Collectors.joining());

        System.out.println("Duplicates:");
        duplicates.forEach(System.out::println);

        System.out.println("\nString without duplicates:");
        System.out.println(uniqueString);
    }
}
