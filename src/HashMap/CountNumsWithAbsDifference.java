package HashMap;

import java.util.HashMap;
import java.util.Map;

public class CountNumsWithAbsDifference {
    public static void main(String[] args) {

        int[] nums = {3,2,1,5,4};
        int k = 2;
        System.out.println(countNums(nums, k));
    }

    private static int countNums(int[] nums, int k) {

        int res = 0;

        Map<Integer,Integer> numMap = new HashMap<>();

        for(int num: nums){

            numMap.put(num, numMap.getOrDefault(num, 0) +1);
            System.out.println(numMap);
            res += numMap.getOrDefault(num - k, 0) + numMap.getOrDefault(num + k, 0);//
        }

        return res;
    }
}
