package Employee;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class sortEmployee {

    static void main() {

        List<EmpClass> empList = Arrays.asList(
                new EmpClass("Alice", "HR", 50000.0),
                new EmpClass("Bob", "IT", 70000.0),
                new EmpClass("Charlie", "IT", 80000.0),
                new EmpClass("Charlie", "IT", 80000.0),
                new EmpClass("David", "HR", 60000.0),
                new EmpClass("Eva", "Finance", 90000.0)

        );

        List<EmpClass> empSal = empList.stream()
                .filter(e -> e.getSalary() > 50000.0).collect(Collectors.toList());

        System.out.println(empSal);
    }
}
