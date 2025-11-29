package Day_02_Filter_Map;

import java.util.List;


public class MapDemo4 {
    public static void main(String[] args) {
        //Retrieve first Character of the given name and Convert it into List

        List<String> names = List.of("Jaya","Aryan", "Vikash", "Arnav");

         List<Character>  firstChar = names.stream()
                .map(str-> str.charAt(0))
                .toList();

        firstChar.forEach(System.out::print);

    }
}
