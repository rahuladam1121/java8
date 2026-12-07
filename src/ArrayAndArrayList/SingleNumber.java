package ArrayAndArrayList;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class SingleNumber {

    public static void main(String[] args) {

        int[] nums = {4,1,2,1,2};
        System.out.println(findOne(nums));
    }

    private static int findOne(int[] nums) {

        List<Integer> list = Arrays.stream(nums)
                .boxed().collect(Collectors.toList());

        Integer map = Arrays.stream(nums).mapToObj(i -> (int) i)
                .collect(Collectors.groupingBy(Function.identity(),Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() == 1)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        return map;

    }
}
