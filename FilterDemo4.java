package Day_02_Filter_Map;

//WAP to print all the words whose length is greater than 3 from String array


import java.util.Arrays;
import java.util.stream.Stream;

public class FilterDemo4 {
    public static void main(String[] args) {

        String[] words = {"Ragni", "Raj", "Tia", "Mohan"};

        System.out.println(Arrays.toString(words));

        Object[]  array = Stream.of(words)
                .filter( word -> word.length()>3)
                .toArray();

        System.out.println(Arrays.toString(array));

    }

}