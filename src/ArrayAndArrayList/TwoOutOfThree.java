package ArrayAndArrayList;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class TwoOutOfThree {
    public static void main(String[] args) {
        int[] nums1 = {1,2,2};
        int[] nums2 = {4,3,3};
        int[] nums3 = {5};
        System.out.println(commonNums(nums1, nums2, nums3));
    }

    private static List<Integer> commonNums(int[] nums1, int[] nums2, int[] nums3) {

        List<Integer> list1 = new ArrayList<>(Arrays.stream(nums1)
                .boxed()
                .distinct()
                .toList());

        List<Integer> list2 = Arrays.stream(nums2)
                .boxed()
                .distinct()
                .toList();
        System.out.println(list2);

        List<Integer> list3 = Arrays.stream(nums3)
                .boxed()
                .distinct()
                .toList();

        for(Integer i: list2){
            list1.add(i);
        }

        for(Integer j: list3){
            list1.add(j);
        }
        System.out.println( list1);

        Map<Integer, Integer> frequencyMap = new HashMap<>();
        List<Integer> resList = new ArrayList<>();

        for(int num: list1){
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0)+1);
        }

        for(Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()){
            if(entry.getValue() >= 2){
                resList.add(entry.getKey());
            }
        }

        return resList;
    }
}
