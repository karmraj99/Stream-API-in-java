import java.util.*;
import java.util.stream.*;

public class separate{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> number = new ArrayList<>();
        number.add(54);
        number.add(98);
        number.add(31);
        number.add(95);
        number.add(34);

        System.out.println("Enter 1 for Separate Odd number");
        System.out.println("Enter 2 for Separate Even number");

        int enter = sc.nextInt();
        
        if(enter == 1){
            odd(number);
        }else{
            even(number);
        }

        sc.close();
    }

    static void odd(List<Integer> list){
        Stream<Integer> stream = list.stream();
        stream.filter(i -> i % 2 != 0).forEach(i -> System.out.println(i));
    }

    static void even(List<Integer> list){
        Stream<Integer> stream = list.stream();
        stream.filter(i -> i % 2 == 0).forEach(i -> System.out.println(i));
    }
}