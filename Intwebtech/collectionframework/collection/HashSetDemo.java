package collectionframework.collection;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class HashSetDemo {
    public static void main(String args[]){
        System.out.println("hello everyone this the most famous coder in the world!");
        List as = Arrays.asList(1,2,3,4);
        
        HashSet hs = new HashSet();
        hs.addAll(as);
        hs.add(22);
        hs.add(40);
        hs.add(62);
        hs.add(90);
        hs.add(212);        
        System.out.println(hs);
        System.out.println(hs.contains(34));
        System.out.println(hs.size());
         

        //HashSet does not follows Insertion order and the value store in the map type in the form of key and value

    }
}
