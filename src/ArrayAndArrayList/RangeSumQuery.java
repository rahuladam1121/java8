package ArrayAndArrayList;

public class RangeSumQuery {

    static int[] nums;
    static void main() {

        int[] nums = {-2, 0, 3, -5, 2, -1};
        System.out.println(sumRange(0,2));
        System.out.println(sumRange(2,5));
        System.out.println(sumRange(0,5));

    }

    public RangeSumQuery(int[] nums){

        this.nums = nums;
    }

    public static int sumRange(int left, int right){

        int sum = 0;

        for(int i = left; i <= right; i++){

            sum += nums[i];
        }
        return sum;
    }
}
