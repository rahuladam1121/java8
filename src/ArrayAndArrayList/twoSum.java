package ArrayAndArrayList;

import java.util.*;

public class twoSum {

    public static void main(String[] args) {

        int[] nums = {2, 7, 11, 15};
        int k = 17;
        System.out.println(Arrays.toString(addition(nums, k)));
    }

    public static int[] addition(int[] nums, int target) {

        Map<Integer, Integer> compliments = new HashMap<>();

        for(int i = 0; i < nums.length; i++){

            int difference  = target - nums[i];

            if(compliments.containsKey(difference)){

                return new int[]{compliments.get(difference), i};
            }
            compliments.put(nums[i], i);
        }

        return new int[]{};
    }
}
