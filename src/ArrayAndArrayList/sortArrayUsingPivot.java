package ArrayAndArrayList;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sortArrayUsingPivot {

    static void main() {

        int[] nums = {9, 12, 5, 10, 14, 3, 10};
        int pivot = 10;

        List<Integer> lessThanPivot = new ArrayList<>();
        List<Integer> equalsToPivot = new ArrayList<>();
        List<Integer> greaterThanPivot = new ArrayList<>();

        for(int i : nums){
            if(i < pivot){
                lessThanPivot.add(i);
            } else if (i > pivot) {
                greaterThanPivot.add(i);
            }else{
                equalsToPivot.add(i);
            }
        }

        int res[] = new int[nums.length];
        int index = 0;

        for(int i : lessThanPivot){

            res[index++] = i;
        }

        for(int i : equalsToPivot){

            res[index++] = i;
        }

        for(int i : greaterThanPivot){

            res[index++] = i;
        }

        System.out.println(Arrays.toString(res));
    }
}
