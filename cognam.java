public class cognam{
    public static void main(String args[]){
        System.err.println("hello");
        System.out.println("Try programiz.pro");
        int cost = 5000;
        float sell = cost;
        for (int i = 0; i < 5; i++) {
            sell -= cost * (5 / 100f); 
        }
        System.out.println(sell);
    }
}