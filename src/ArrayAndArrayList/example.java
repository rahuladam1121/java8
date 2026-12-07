package ArrayAndArrayList;

import java.util.List;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class example {

    static void main() {

        //* - input: aabbccc - returns: a2b2c3
        //* - input: xytxty - returns: t2x2y2
        //* - input: ccbaaa - returns: a3bc2 (please note only 'b' is returned, not 'b)

        String str1 = "aabbccc";
        String str2 = "xytxty";
        String str3 = "ccbaaa";

        System.out.println(charFrequency(str1));
        System.out.println(charFrequency(str2));
        System.out.println(charFrequency(str3));
    }

    static String charFrequency(String s){

        return  s.chars().mapToObj(c -> (char) c)
                .collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting()))
                .entrySet()
                .stream()
                .map(entry -> entry.getValue() == 1 ?
                        String.valueOf(entry.getKey())
                        : entry.getKey() + String.valueOf(entry.getValue()))
                .collect(Collectors.joining());

    }
}
