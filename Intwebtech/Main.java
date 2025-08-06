

public class Main {

    public static void main(String args[]){
        String s1 ="3902";
        int n = s1.length();
         while(n>2){
            String s ="";
            for(int i=1; i<s1.length(); i++){
                int cal = ((s1.charAt(i-1) -'0') + s1.charAt(i) -'0') %10;
                s += (char)(cal + '0');
                System.out.println(s);
            }
           
            n= s.length();
            s1="";
            s1+=s;
        }
    }
    
}