package ArrayAndArrayList;

import java.util.Arrays;

public class MoveZerosToRight {

    static void main() {

        int[] nums = {2,3,1,0,5,0,12,0};

        int count = 0;
        int insertPosition = 0;

        for(int i: nums){

            if(i != 0){
                nums[insertPosition++] = i;
            }
        }

        while(insertPosition < nums.length){

            nums[insertPosition++] = 0;
            count++;
        }

        System.out.println("Array: "+Arrays.toString(nums)+"\nMoves: "+count);
    }
}
