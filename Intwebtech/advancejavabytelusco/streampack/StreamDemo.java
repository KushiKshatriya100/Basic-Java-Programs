package advancejavabytelusco.streampack;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;

/*The Stream class in Java is used to process collections in a fuctional ,declarative, and readable way. It allows operations like filtering , mapping , reducing and supports lazy evaluation and parallel processing, Unlike collecitons , streams don't store data- they just operate on it. This leadsto cleaner , more efficient and more maintainable code when handling large or complex datasets. */

/*A Predicate in Java is a functional interface (Predicate<T>) that represents a boolean-valued function of one argument. It's commonly used in methods like filter() to test whether an element satisfies a condition. You can use it with lambda expressions for concise logic. */

public class StreamDemo {
    public static void main(String args[]){
        System.out.println("Hello it's me! ");
        List<Integer> list = Arrays.asList(2,3,1,7,9,4,6);

        Predicate<Integer> p = n -> n%2==0;

        Stream<Integer> s1 = list.stream();
        Stream<Integer> s2 = s1.filter(n -> n%2==0);//here the filter is filterate the value on the basis of odd and even
        Stream<Integer> s3 = s2.map(n-> n*2);   //here we perform the doubling of the value and for your kind information you can perform any operation according to your choice
        int result = s3.reduce(0,(c,e)-> c+e);
        System.out.println("Result : " + result);
        // s3.forEach(n -> System.out.print(n + " ")); 

        

        int num = list.stream().filter(p)
                               .map(n -> n*2)
                               .reduce(0,(c,e)->c+e);
        System.out.println("The final num is : " + num);

        
        
        // s1.forEach(n -> System.out.print(n + " ")); //stream has already been operated upon or closed
 

        
    }
}
