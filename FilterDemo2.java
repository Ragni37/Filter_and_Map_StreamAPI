package Day_02_Filter_Map;

//Retrieve all the which is starts with 'A'

import java.util.Arrays;
import java.util.List;

public class FilterDemo2 {
    public static void main(String[] args) {

        List<String>  listOfNames = Arrays.asList("Aman", "Raman", "Abhishek", "Ayushi", "Aman");
        listOfNames.stream()
                .distinct()
                .filter(names -> names.startsWith("A"))
                .forEach(System.out::println);
    }

}
