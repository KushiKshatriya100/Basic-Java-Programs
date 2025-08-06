package stringpack;
/*Task 1 :-  Write your own method count occurance having two parameters first is compulsory and second is optional first is your character and second is start index*/
/*Task 2 :-  Create a Method to find all occurance of given character or string in reverse order of the given string without using any builtin method */

public class Occurrence{
    String s;
    int count;
    Occurrence(String s){
        this.s = s;
        this.count=0;
    }    
    public int countOccurrence(String str){
        boolean flag ;
        int j=0;
        for(int i=0; i<s.length()-str.length()+1; i++){
            int k=0; flag=true;
             for(j=i; j<str.length()+i; j++){
                    if(!(s.charAt(j)==str.charAt(k))){
                            flag = false;}
                            k++;
            }
            if(flag == true){
                count++;
            }
        }
        return count;
    }
    public int countOccurrence(String str,int index){
        boolean flag ;
        int j=0;
        if(index>=0){
        for(int i=index; i<s.length()-str.length()+1; i++){
            int k=0; flag=true;
             for(j=i; j<str.length()+i; j++){
                    if(!(s.charAt(j)==str.charAt(k))){
                            flag = false;}
                            k++;
            }
            if(flag == true){
                count++;
            }
        }
    }else{
        for(int i=s.length()-1+index; i>=str.length()-1+index; i--){
            int k=str.length()-1; flag=true;
             for(j=i; j>i-str.length()-1; j--){
                    if(!(s.charAt(j)==str.charAt(k))){
                            flag = false;}
                            k--;
                            break;
            }
            if(flag == true){
                count++;
            }
        }
    }
        return count;
    }
    public int countOccurrence(char ch){
        for(int i=0; i<s.length(); i++){
            if(s.charAt(i)==ch){
                count++;
            }
        }
        return count;
    }
    public int countOccurrence(char ch, int index){
        if(index>=0){
            for(int i=index; i<s.length(); i++){
                if(s.charAt(i)==ch){
                    count++;
                }
            }
        }
        else if(index<0){
            for(int i=s.length()+index-1; i>=0; i--){
                if(s.charAt(i)==ch){
                    count++;
                }
            }
        }
        return count;
    }
}
// public class Assignment14 { 
//     public static void main(String args[]){
//         Occurrence oc = new Occurrence("kushikushikhushikushikushi");
//         System.out.println(oc.countOccurrence("kushi",-4));
//     }
// }
