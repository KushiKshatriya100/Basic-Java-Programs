package stringpack;
//Task :-  String Methods of Java these are String Methods
public class BuiltInMethod {
    public static void main(String args[]){
        String s ="Hello I am Khushi";
        int len = s.length();     //Return integer -> Total length including space
        char c = s.charAt(6);   //Return a character -> at index 3
        int ind= s.indexOf('e');    //Return integer -> Index value of character 'e'
        ind = s.lastIndexOf('e');   //Return integer -> Index value of character 'e' from last 
        ind = s.indexOf("am");     //Return integer -> Index of String of String character =>8
        ind = s.lastIndexOf("llo");    //Return integer -> Index String where the first l is pointing =>2
        char[] ca = s.toCharArray();      //Return the character Array of a String
        byte[] cb = s.getBytes();  //Data need to convert in bytes at physical layer data transmission     //Return the bytes Array of String  72 101 108 108 111 32 73 32 97 109 32 75 104 117 115 104 105
        s=s.toUpperCase();     //Return the String -> convert all characters of the String in Caps 
        s=s.toLowerCase();      //Return the String -> convert all characters of the String in Small Letters
        String s1 ="Hello I AM Khushi";
        boolean bool = s.equals(s1);   //Returns the boolean value ->Content Checking =>false
        bool = s.equalsIgnoreCase(s1);  //Retruns boolean -> Content Checking with Ignore capital and small letter problem because here the difference b/w ascii of a and A Will be same =>True
        int comp_ind = s.compareTo(s1); //Returns Integer Value -> (if Equal:0 , if s<s1 1, if s>s1 -1 )=>32
        String subString = s.substring(3,6);   //3 include but 6 is exclude 
        String subString1 = s.substring(6);     //6th index to end of the String
        s.trim();  // Always Remove Leading and Trailing Space of String
        
        System.out.println("Updated String is : " + s + " Length " +len);
        for(int i=0; i<cb.length; i++){
            System.out.print(cb[i] + " ");
        }
        System.out.println("\nBoolean value " + bool);
        System.out.println("compareTo Index value " + comp_ind);
        System.out.println("SubString First " + subString);
        System.out.println("SubString Second " + subString1);
    }
}  
