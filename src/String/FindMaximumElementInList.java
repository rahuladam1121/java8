package String;

import java.util.List;
import java.util.Optional;

public class FindMaximumElementInList {

    public static void main(String[] args) {

        List<Integer> numList = List.of(10, 20, 30, 5);
        System.out.println(findMax(numList).orElse(null));
    }

    private static Optional<Integer> findMax(List<Integer> numList) {

        return numList.stream().max(Integer::compareTo);
    }
}
