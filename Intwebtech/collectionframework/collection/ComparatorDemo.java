package collectionframework.collection;

import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class ComparatorDemo {
    public static void main(String args[]){

        Comparator<Integer> comp = new Comparator<Integer>(){
            public int compare(Integer i , Integer j){
                if(i%10 > j%10)
                    return 1;
                else
                    return -1;
            }
        };

        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(13);
        list.add(54);
        list.add(67);
        list.add(12);
        list.add(22);
        System.out.println(list);

        Collections.sort(list,comp);
        System.out.println(list);
    }    
}
