package String;

import java.util.Arrays;
import java.util.List;

public class RemoveDuplicatesFromList {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(4, 2, 7, 4, 3, 2, 8);
        List<Integer> UniqueNumberedList = removeDuplicates(numbers);
        System.out.println(UniqueNumberedList);

    }

    private static List<Integer> removeDuplicates(List<Integer> numbers) {

        List<Integer> num = numbers.stream()
                .distinct().toList();
        return num;
    }
}
