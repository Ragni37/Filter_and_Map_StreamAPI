package Day_02_Filter_Map;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

record player(Integer id, String name){}

public class MapDemo3 {
    public static void main(String[] args) {
        //Get the name of the player in upper-case from player object where duplicate should not be there

        // Using Set
        Set<String> collect = createPlayerList()
                .stream()
                .map(player -> player.name().toUpperCase())
                .collect(Collectors.toSet());

        collect.forEach(System.out::println);
    }

    public static List<player> createPlayerList() {
        List<player> al = new ArrayList<>();
        al.add(new player(7, "Mahi"));
        al.add(new player(18, "Virat"));
        al.add(new player(45, "Rohit"));
        al.add(new player(7, "Mahi"));
        al.add(new player(5, "Sachin"));
        al.add(new player(67, "Pandya"));

        return al;
    }
}

        /*
        al.stream()
             .distinct()
                   .map(player -> player.name().toUpperCase())
                        .forEach(System.out::println);
                */





