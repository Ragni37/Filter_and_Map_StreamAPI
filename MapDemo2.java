package Day_02_Filter_Map;

import java.util.ArrayList;
import java.util.List;

record Employees(Integer id, String name, Double salary){}

public class MapDemo2 {
    public static void main(String[] args) {
        //Add 500D in the salary for all the employees

        List<Employees> listOfEmp = new ArrayList<>();
        listOfEmp.add(new Employees(111, "Raj", 1000D));
        listOfEmp.add(new Employees(112, "Rahul", 2000D));
        listOfEmp.add(new Employees(113, "Rohan", 3000D));
        listOfEmp.add(new Employees(114, "Raj", 4000D));


listOfEmp.stream()
        .map(emp-> emp.salary()+ 500)
        .forEach(System.out::println);


    }
}
