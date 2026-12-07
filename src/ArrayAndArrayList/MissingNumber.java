package ArrayAndArrayList;

import java.util.Arrays;

public class MissingNumber {

    static void main() {

        int[] nums = {0,1};

        int n = nums.length;

        int totalSum = (n * (n + 1)) / 2;
        int actualSum = Arrays.stream(nums).sum();
        System.out.println(totalSum - actualSum);
    }
}
