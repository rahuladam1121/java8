package String;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CountFrequencyOfEachCharacterInString {

    public static void main(String[] args) {

        String str = "banana";
        Map<Character, Long> CharFrequency = findFrequencyOfCharacters(str);
        System.out.println(CharFrequency);
    }

    private static Map<Character, Long> findFrequencyOfCharacters(String str) {


        Map<Character, Long> Chars = str.chars()
                .mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        return Chars;
    }
}
