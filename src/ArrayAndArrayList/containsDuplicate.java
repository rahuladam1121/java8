package ArrayAndArrayList;

import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.stream.IntStream;

public class containsDuplicate {
    public static void main(String[] args) {

        int[] nums = {1,1,1,3,3,4,3,2,4,2};
        int[] nums1 = {99,98,97};
        System.out.println(doesDuplicateExist(nums));
        System.out.println(doesDuplicateExist(nums1));
        System.out.println(doesDuplicateExistUsingSet(nums));
        System.out.println(doesDuplicateExistUsingSet(nums1));
    }

    private static boolean doesDuplicateExistUsingSet(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for(int i : nums){
            if(
                set.contains(i)
            )return true;
            set.add(i);
        }
        return false;
    }

    private static boolean doesDuplicateExist(int[] nums) {

        IntStream distinct = Arrays.stream(nums).distinct();
        return nums.length > distinct.count();

    }
}
