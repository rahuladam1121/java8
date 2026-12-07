package String;

import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CharacterFrequencySortedAlphabetically {


    public static String compress(String str){

        return str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .map(entry -> entry.getValue() == 1
                        ? String.valueOf(entry.getKey())
                        : entry.getKey() + String.valueOf(entry.getValue())
                        ).collect(Collectors.joining());

    }

    static void main() {

        System.out.println(compress("aabbccc"));
        System.out.println(compress("xytxty"));
        System.out.println(compress("ccbaaa"));

    }


}
