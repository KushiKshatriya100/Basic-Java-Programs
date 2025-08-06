package stringpack;

public class Padding {
    String s;
    Padding(String s ){
        this.s =s;
    }
    public String lpad(int n, char ch){
        int len=s.length();
        for(int i=s.length(); i<len+n; i++){
            s=s+ch;
        }
        return s;
    }
    public String rpad(int n, char ch){
        int len=s.length();
        String s1="";
        for(int i=0; i<n; i++){
            s1=s1+ch;
        }
        s=s1+s;
        return s;
    }
}
// public class Assignment1{
//     public static void main(String[] args) {
//         Padding p1 = new Padding("278");
//         System.out.println(p1.lpad(3,'#'));
//         System.out.println(p1.rpad(3,'0'));
//     }
    
// }
