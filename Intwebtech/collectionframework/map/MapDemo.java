package collectionframework.map;


import java.util.Map;
import java.util.HashMap;
public class MapDemo {
    public static void main(String args[]){
        System.out.println("Hello it's me we lot's of grace!");

        Map mp = new HashMap();
        mp.put(101,"Khushi");
        mp.put(102,"Priya");
        mp.put(103,"Anushka");
        mp.put(104,"Virat");

        System.out.println(mp);

        System.out.println(mp.size());
        System.out.println(mp.get(102));
        System.out.println(mp.containsKey(108));
        System.out.println(mp.containsValue("Priya"));
        mp.clear();
        System.out.println(mp);
    }
}
