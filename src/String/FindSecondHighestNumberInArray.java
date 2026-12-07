package String;

import java.util.Arrays;
import java.util.Comparator;

public class FindSecondHighestNumberInArray {
    public static void main(String[] args) {

        int[] numbers = {4, 1, 7, 3, 8, 6, 5};
        FindSecondHighestNumberInArray findSecondHighestNumberInArray = new FindSecondHighestNumberInArray();
        System.out.println(findSecondHighestNumberInArray.findSecondHighest(numbers));
    }

     int findSecondHighest(int[] num) {

        int SecondHighestNumber = Arrays.stream(num).boxed().sorted(Comparator.reverseOrder()).skip(1)
                .findFirst().orElseThrow(() -> new RuntimeException("No second highest number found"));

        return SecondHighestNumber;
    }

}
