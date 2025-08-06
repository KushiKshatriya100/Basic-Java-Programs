package collectionframework.map;
import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Set;
import java.util.Iterator;
import java.util.Map;
public class HashMapDemo {
    public static void main(String args[]){
        System.out.println("It's me ! ONe of the favorite girl of the world");
        HashMap<Integer , String> hm = new HashMap<>();
        hm.put(101 , "Priya");
        hm.put(102 , "Muskan");
        hm.put(103 , "Jiya");
        hm.put(108 , "Siya");
        hm.put(104 , "Niaa");
        hm.put(109 , "Liya");

        System.out.println(hm);

        
        Set set = hm.entrySet();
        Iterator itr = set.iterator();

        while(itr.hasNext()){
            Map.Entry entry = (Map.Entry)itr.next();
            System.out.println(entry.getKey() + " -> " + entry.getValue() + " ");
        }

        System.out.println("This is the first way to print HashMap data ");

        for(Map.Entry me : hm.entrySet()){
            System.out.println(me.getKey() + " -> " + me.getValue());
        }        

        

    }
}
