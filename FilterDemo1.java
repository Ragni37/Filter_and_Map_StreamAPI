package Day_02_Filter_Map;

// Filter all the even number from Collection with and without Stream API

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class FilterDemo1 {
    public static void main(String[] args) {

        List<Integer> listOfNumber = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11);

        //Without Stream

        List<Integer> evenList = new ArrayList<>();
        for (Integer n : listOfNumber){
            if (n%2==0){
                evenList.add(n);
            }
        }
        System.out.println("Without stream API");
        evenList.forEach(System.out::println);

        // Using Stream API
        System.out.println("With Stream API");

        listOfNumber.stream()
                .filter(n-> n%2==0)
                .forEach(System.out::println);






    }
}
