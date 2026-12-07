package ArrayAndArrayList;

import java.util.Arrays;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SingleNumberIII {
    public static void main(String[] args) {
        
        int[] nums = {1,2,1,3,2,5};
        System.out.println(Arrays.toString(findOne(nums)));
    }

    private static int[] findOne(int[] nums) {

        Map<Integer, Long> map = Arrays.stream(nums)
                .mapToObj(i -> (int) i) // Convert to Integer for Collectors.groupingBy
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        // Step 2: Filter out numbers occurring exactly 2 times and collect into int[]
        return map.entrySet().stream()
                .filter(entry -> entry.getValue() != 2) // Keep only numbers not occurring 2 times
                .mapToInt(Map.Entry::getKey) // Convert to int
                .toArray(); // Convert stream to int[]
    }
}
