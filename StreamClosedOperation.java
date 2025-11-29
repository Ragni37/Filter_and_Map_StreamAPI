package Day_02_Filter_Map;

//The following program explains that once a Stream is closed OR consumed by terminal method then
//we can't re-use that Stream, If we try to re-use then at runtime java.lang.IllegalStateException
//will be generated as shown in the program.



import java.util.stream.Stream;

public class StreamClosedOperation {
    public static void main(String[] args)
    {
        Stream <Integer> stream = Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println(stream);// Printing Stream referance
        stream.forEach(System.out::println);
    }
}
