package collectionframework.collection;
import java.util.TreeSet;
public class TreeSetDemo {
    public static void main(String[] args) {
        System.out.println("Hello this is the most elegent girl in the world!");

        TreeSet ts = new TreeSet();
        // ts.add(12);
        // ts.add(42);
        // ts.add(62);
        // ts.add(17);
        // ts.add(32);

System.out.println(ts);
ts.add("Khushi");
ts.add("Lavanya");
ts.add("Lakshya");
ts.add("priya");

System.out.println(ts + " " + ts.size() + " " + ts.contains("Lakshya"));

ts.clear();

    }
}
