package String;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CheckIfEachCharacterHasSameNumberOfOccurance {

    public static void main(String[] args) {

        String str = "abacbc";
        System.out.println(checkOccurances(str));
    }

    static boolean checkOccurances(String str){

        Map<Long, Long> frequencyMap = str.chars()
                .mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .values()
                .stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(frequencyMap);

        return frequencyMap.size() == 1;
    }
}
