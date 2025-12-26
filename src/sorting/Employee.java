package sorting;

public class Employee implements Comparable<Employee>{

    int id;

    public String getName() {
        return name;
    }

    String name;

    public Employee(int id){
        id=id;

    }
    @Override
    public int compareTo(Employee o) {
        return 1;
    }
}
