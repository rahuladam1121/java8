package String;

import java.util.HashSet;
import java.util.Set;

public class FindFirstRepeatedCharacter {

    public static void main(String[] args) {

        String str = "iswiwss";

        Set<Character> charSet = new HashSet<>();

        Character result = str.chars().
                mapToObj(c -> (char) c)
                .filter(ch -> !charSet.add(ch))
                .findFirst()
                .orElse(null);

        System.out.println(result);
    }
}
