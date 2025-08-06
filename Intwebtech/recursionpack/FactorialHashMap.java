package recursionpack;
import java.util.Map;
import java.util.HashMap;
public class FactorialHashMap{
    public static void main(String args[]){
        int n =factorialHashMap(6, new HashMap<>());
        System.out.println(n);

    }
    public static int factorialHashMap(int n,Map<Integer,Integer> memo){
        if(n==0 || n==1)return 1;
        if(memo.containsKey(n))return memo.get(n);
        int result = n*factorialHashMap(n-1,memo);
        memo.put(n,result);
        return result;
    }
}