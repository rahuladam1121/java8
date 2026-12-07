package Employee;

public class EmpClass {

    //Filter Employees salary > 50000
    //
    //("Alice", "HR", 50000),("Bob", "IT", 70000),("Charlie", "IT", 80000),("David", "HR", 60000),("Eva", "Finance", 90000)

    private String name;
    private String dept;
    private Double salary;

    public EmpClass(String name, String dept, Double salary) {
        this.name = name;
        this.dept = dept;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDept() {
        return dept;
    }

    public void setDept(String dept) {
        this.dept = dept;
    }

    public Double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return "EmpClass{" +
                "name='" + name + '\'' +
                ", dept='" + dept + '\'' +
                ", salary=" + salary +
                '}';
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
