package stringpack;
//Task :-  String Methods of Java these are String Methods
public class BuiltInMethod2 {
    public static void main(String args[]){
        StringBuilder s = new StringBuilder("     Priya Malhotra   ");
        s.replace(0,1,"Ji");
        //s.replaceAll(6, 8,"Kal");     //Not Exists here
        s.delete(2,4);
        //s.deleteAll(2);   //Not Exists here
        s.substring(3,5); //Returns the SubString of an String 
        //s.trim(); //Not Exists Here
        s.toString().trim(); //Now it remove spaces
        System.out.println("After removing Spaces "+ s.toString().trim() );
        // OwnMethod1 o1 = new OwnMethod1();
        EncryptDecrypt str1 = new EncryptDecrypt("ABCDEFGHIJKLMNOPQRSTUVWXYZ");
        String sub = str1.encrypt(4);
        System.out.println(sub);
        Occurrence oc = new Occurrence("ababababababba");
        System.out.println(oc.countOccurrence('a'));
        Pattern p1 = new Pattern("ababababb");
        System.out.println(p1.countPattern("ab", 2, "a"));
        Negative ng = new Negative("Priya Malhotra");
        System.out.println(ng.negCharAt(-2));
        System.out.println(ng.negCharAt(2));
        Conversion cv = new Conversion("abcdefghi");
        System.out.println(cv.caseConversion());
        Padding p = new Padding("Khushi");
        System.out.println(p.lpad(4,'$'));
        System.out.println(p.rpad(4,'$'));
    }
        
            
}
