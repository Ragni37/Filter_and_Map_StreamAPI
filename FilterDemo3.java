package Day_02_Filter_Map;

//Fetch all the Employees name whose salary is greater than 50K and convert to List

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

record Employee(Integer id, String name, Double salary){

}

public class FilterDemo3 {
    public static void main(String[] args) {
        ArrayList<Employee> listOfEmployee = new ArrayList<>();
        listOfEmployee.add(new Employee(111, "Rohan", 56000D));
        listOfEmployee.add(new Employee(222, "Sakshi", 50000D));
        listOfEmployee.add(new Employee(333, "Smriti", 46000D));
        listOfEmployee.add(new Employee(444, "Rohit", 76000D));
        listOfEmployee.add(new Employee(555, "Raman", 52000D));

        List<Employee> filteredSal =listOfEmployee.stream()
                .filter(emp -> emp.salary()>50000)
                .collect(Collectors.toList());

        filteredSal.forEach(emp -> System.out.println(emp.name()));



    }
}
