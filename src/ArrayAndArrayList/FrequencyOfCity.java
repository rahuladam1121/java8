package ArrayAndArrayList;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FrequencyOfCity {

    static void main() {

        List<String> cityList = Arrays.asList("New York","Seatle","chicago","NEW YORK");

        Map<String, Long> cityFrequency = cityList.stream().map(city -> city.toLowerCase())
                .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()));

        System.out.println(cityFrequency);
    }

}
