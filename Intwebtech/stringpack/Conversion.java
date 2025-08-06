package stringpack;

public class Conversion{
    public String s;
    public Conversion(String s){
        this.s = s;
    }
    public String caseConversion(){
        int index;char ch;
        for(int i=0; i<s.length(); i++){
            if(i%2!=0){
                index = (int)s.charAt(i);
                if(index>=60 && index<=90){
                    ch= (char)((int)s.charAt(i)+32);
                    s=s.replace(s.charAt(i),ch);
                }
            }
            else{
                index = (int)s.charAt(i);
                if(index>=97 && index<=122){
                    ch = (char)((int)s.charAt(i)-32);
                    s=s.replace(s.charAt(i),ch);
                }
            }
        }
        return s;
    } 
}
// public class Assignment {
//     public static void main(String args[]){
//         Conversion cc = new Conversion("ABCDEFGHTIJKLM");
//         System.out.println(cc.caseConversion());
//     }
// }
