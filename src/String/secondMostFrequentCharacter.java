package String;

import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public class secondMostFrequentCharacter {

    public static void main(String[] args) {
        String s = "Rahul Rajesh Adam";

        String input = s.replaceAll("\\s+", "").toLowerCase();

        Map<Character, Long> frequencyMap = input.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        Optional<Map.Entry<Character, Long>> secondMostFrequentChar = frequencyMap.entrySet()
                .stream()
                .sorted((e1, e2) -> Long.compare(e2.getValue(), e1.getValue()))
                .skip(1)
                .findFirst();

        System.out.println(secondMostFrequentChar);
        
    }

}
