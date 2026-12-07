package ArrayAndArrayList;

import java.util.*;
import java.util.stream.Collectors;

public class CommonElementsInTwoArrays {

    static void main() {

        int[] arr1 = {1,3,4,5,6,7};
        int[] arr2 = {2,3,5,9};

        HashSet<Integer> numSet = new HashSet<>();

        for(int i : arr1){

            numSet.add(i);
        }

        List<Integer> arrList = new ArrayList<>();

        for(int j = 0; j < arr2.length; j++){

            if(numSet.contains(arr2[j])){

                arrList.add(arr2[j]);
            }
        }

        List<Integer> result = Arrays.stream(arr1).boxed()
                        .filter(i -> Arrays.stream(arr2).anyMatch(x -> x == i))
                                .collect(Collectors.toList());

        System.out.println("Using Streams: "+ result);

        System.out.println("Using Set: "+arrList);
    }
}
