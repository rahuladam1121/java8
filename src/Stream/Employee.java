package Stream;

public class Employee {
    String name;
    String dept;
    double salary;
    public Employee(String name, String dept, double salary) {
        this.name = name; this.dept = dept; this.salary = salary;
    }
    public String getDept() { return dept; }
    public double getSalary() { return salary; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", dept='" + dept + '\'' +
                ", salary=" + salary +
                '}';
    }
}
