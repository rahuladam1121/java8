package ArrayAndArrayList;

import java.util.*;

public class DuplicateElementsAndTheirIndex {

    static void main() {

        List<Integer> numList = Arrays.asList(1,2,3,4,3,1);

        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < numList.size(); i++) {

            if (map.containsKey(numList.get(i))) {
                System.out.println(i + "=" + numList.get(i));
            } else {
                map.put(numList.get(i), i);
            }
        }
    }
}
