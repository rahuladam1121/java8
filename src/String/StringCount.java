package String;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StringCount {
    public static void main(String[] args) {

        String s = "India is my country and i love my Country";
        long res = Arrays.stream(s.split(" "))
                .filter(word -> word.equalsIgnoreCase("country"))
                .count();
        System.out.println(res);
        long count = s.chars().filter(x -> x == 'I').count();
        System.out.println(count);
    }
}
