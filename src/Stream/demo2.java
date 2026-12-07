package Stream;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class demo2 {

    public static void main(String[] args) {
        String s = "India is my country and i love my country";

        System.out.println(checkFrequency(s));
    }

    public static Map<String, Long> checkFrequency(String s){

        Map<String, Long> frequencyMap = Arrays.stream(s.split("\\s+"))
                .map(String::toLowerCase)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        return frequencyMap;
    }


}
