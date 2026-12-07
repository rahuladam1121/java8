package Stream;


import java.util.*;
import java.util.stream.Collectors;

public class demo {
    public static void main(String[] args) {

    Employee emp = new Employee("Rahul", "IT", 50000);
    Employee emp1 = new Employee("Rohan", "Accounting", 60000);
    Employee emp2 = new Employee("Viraj", "HR", 70000);
    Employee emp3 = new Employee("Sam", "Partner", 70000);
    Employee emp4 = new Employee("Sonal", "IT", 40000);

        List<Employee> empList = new ArrayList<>();
        empList.add(emp);
        empList.add(emp1);
        empList.add(emp2);
        empList.add(emp3);
        empList.add(emp4);

//        System.out.println(empList);

    Employee employee = empList.stream()
            .sorted(Comparator.comparing(Employee::getSalary).reversed())
            .skip(1)
            .findFirst()
            .orElse(null);

        System.out.println(employee);

        System.out.println("-----------------------------------------------------------------------------------------");

        //For destict salaries
        Employee employee1 = empList.stream()
                .collect(Collectors.groupingBy(Employee::getSalary))
                .entrySet()
                .stream()
                .sorted(Map.Entry.<Double, List<Employee>>comparingByKey().reversed())
                .skip(1)
                .findFirst()
                .map(entry -> entry.getValue().get(0))
                .orElse(null);

        System.out.println(employee1);

        System.out.println("-----------------------------------------------------------------------------------------");

//To group the employees with their respective dept.
        Map<String, Optional<Employee>> result =
                empList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDept,
                                Collectors.maxBy(
                                        Comparator.comparing(Employee::getSalary))));

        System.out.println(result);

        System.out.println("-----------------------------------------------------------------------------------------");

        //To find emp with duplicate salary.
        Map<Double, List<Employee>> result1 =
                empList.stream()
                        .collect(Collectors.groupingBy(Employee::getSalary));

        result1.entrySet().stream()
                .filter(e -> e.getValue().size() > 1)
                .forEach(System.out::println);

        System.out.println("-----------------------------------------------------------------------------------------");

        //Count the employees in each dept
        Map<String, Long> empCount =
                empList.stream()
                        .collect(Collectors.groupingBy(
                                Employee::getDept,
                                Collectors.counting()));
        System.out.println(empCount);

        System.out.println("-----------------------------------------------------------------------------------------");

        Map<String, List<Employee>> grpEmpByDeptAndSortBySlry = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.collectingAndThen
                        ( Collectors.toList(), list -> list.stream()
                                .sorted(Comparator.comparing(Employee::getSalary).reversed()
                                ).toList())));

        System.out.println(grpEmpByDeptAndSortBySlry);

        System.out.println("-----------------------------------------------------------------------------------------");
        List<Employee> empsWithSalaryGreaterThan10K = empList.stream()
                .filter(e -> e.getSalary() > 50000)
                        .collect(Collectors.toList());

        empsWithSalaryGreaterThan10K.forEach(System.out::println);

        System.out.println("-----------------------------------------------------------------------------------------");
        //Two Highest paid emp
        List<Employee> topTwoEmpWithHighestSlry = empList.stream()
                .sorted(Comparator.comparing(Employee::getSalary).reversed())
                .limit(2)
                .toList();

        System.out.println(topTwoEmpWithHighestSlry);

        System.out.println("-----------------------------------------------------------------------------------------");

        Map<String, Employee> highestSalaryFromEachDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDept, Collectors.collectingAndThen(
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),Optional::get
                        ))
                        );

        highestSalaryFromEachDept.forEach((dept, empl) -> System.out.println(dept + "->" + empl));

        System.out.println("-----------------------------------------------------------------------------------------");

        Map<String, List<Employee>> secondHighestPaidEmpFromEachDept = empList.stream()
                .collect(Collectors.groupingBy(Employee::getDept))
                .entrySet()
                .stream()
                .collect(Collectors.toMap(Map.Entry::getKey,
                        e -> {
                    Optional<Double> secondSalary = e.getValue().stream()
                            .map(Employee::getSalary)
                            .distinct()
                            .sorted(Comparator.reverseOrder())
                            .skip(1)
                            .findFirst();

                    return secondSalary.map(sal -> e.getValue().stream()
                            .filter(emply -> emply.getSalary() == sal)
                            .toList())
                            .orElse(List.of());
                        }));
    }

}
