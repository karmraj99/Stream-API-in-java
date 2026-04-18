import java.util.*;
import java.util.stream.*;;

public class StreamDemo {
    public static void main(String[] args) {
        //ways to use Stream

        //1. empty Stream
        Stream<Object> emptyStream = Stream.empty();

        //2. array, object, collection
        String name[] = {"Ram", "Sayam", "Mina"};
        Stream<String> arrayStream = Stream.of(name);
        arrayStream.forEach(i -> System.out.println(i));

        //3. by Anonymous array
        IntStream  anonymousArrayStream = Arrays.stream(new int[]{43, 56, 34, 23});
        anonymousArrayStream.forEach(i -> System.out.println(i));
    }
}
