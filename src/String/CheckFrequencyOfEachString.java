package String;

import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class CheckFrequencyOfEachString {

    public static void main(String[] args) {

        String s = "India is my country and i love my country";
        System.out.println(checkFrequency(s));


    }

    private static Map<String, Long> checkFrequency(String s) {


        Map<String, Long> map = Arrays.stream(s.split("\\s+"))
                .map(String::toLowerCase)
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        return map;
    }


}
