package ArrayAndArrayList;

import java.util.Arrays;
import java.util.List;

public class SumOfElementsInList {

    static void main() {

        List<Integer> numList = Arrays.asList(1,2,4,5,12);

        int sum = numList.stream().reduce(Integer::sum).get();

        System.out.println(sum);
    }
}
