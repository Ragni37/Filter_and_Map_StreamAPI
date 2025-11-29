package Day_02_Filter_Map;

import java.util.Arrays;
import java.util.List;

public class MapDemo1 {
    public static void main(String[] args) {
        // Add constant value 10 to all the numbers

        List<Integer> listOfNumbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        listOfNumbers.stream()
                .map(num -> num+10)
                .forEach(System.out::println);




        // Fetch all the unique even numbers and find the cube of those numbers
        System.out.println("Cube of all unique even numbers");

        List<Integer> list = List.of(2, 3, 5, 8, 9, 7, 10, 2, 8, 7);

        list.stream()
                .distinct()
                .filter(num -> num%2==0)
                .map(n-> n*n*n)
                .forEach(System.out::println);
    }
}
