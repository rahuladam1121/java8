/*
Given a sorted array of distinct integers and a target value, return the index if the target is found.
If not, return the index where it would be if it were inserted in order.
You must write an algorithm with O(log n) runtime complexity.

Example 1:
Input: nums = [1,3,5,6], target = 5
Output: 2

Example 2:
Input: nums = [1,3,5,6], target = 2
Output: 1

Example 3:
Input: nums = [1,3,5,6], target = 7
Output: 4

 */

package ArrayAndArrayList;

public class SearchInsertPosition {
    public static void main(String[] args) {

        int[] nums = {1,3,5,6};
        int target = 5;
        System.out.println(searchPosition(nums,target));
        System.out.println(searchPosition(nums,2));
        System.out.println(searchPosition(nums,7));
    }

    private static int searchPosition(int[] nums, int target) {

        int size = nums.length;
        int position = 0;
        for(int i = 0; i < size; i++){
            if(nums[i] >= target){
                position = i;
                break;
            }else if(i == size -1){
                position = size;
            }
        }
        return position;
    }
}
