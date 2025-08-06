package stringpack;

public class Negative{
    String s ;
    Negative(String s){
        this.s =s;
    }
    public char negCharAt(int index){
        if(index<0){
            index=s.length()+index;
        }
        return s.charAt(index);
    }
}
// public class Assignment {
//     public static void main(String args[]){
//         Negative n1 = new Negative("khushi");
//         // n1.negCharAt(-1);
//         System.out.println(n1.negCharAt(-1));
//     }    
// }
