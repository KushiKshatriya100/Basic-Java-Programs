package advancejavabytelusco.streampack;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;
public class StreamDemo1 {
    public static void main(String args[]){
        List<String> names = List.of("Khushi","happy","Lavnya","king","Lakshya");
        List<String> list1 = names.stream().filter(e->e.startsWith("L")).collect(Collectors.toList());
        System.out.println(list1);

        List<Integer> numbers1 = List.of(23,45,67,89, 9 ,1,2,12,23,34,45,56,67);
        List<Integer> list21 = numbers1.stream().filter(e->e%2==0).collect(Collectors.toList());
        System.out.println(list21);



        List<Integer> numbers = List.of(23,45,67,89, 9 ,10,2,12,23,34,45,56,67);
        List<Integer> list2 = numbers.stream().map(e->e%2).collect(Collectors.toList());
        System.out.println(list2);

        // numbers.stream().forEach(System.out::println);

        // numbers1.stream().forEach(System.out::println);
        // numbers.stream().sorted().forEach(System.out::println);

        // numbers.stream().min((a,b)->a.compareTo(b)).get();
        System.out.println(numbers.stream().min((a,b)->a.compareTo(b)).get());
    }    
}
