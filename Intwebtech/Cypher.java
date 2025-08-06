import java.util.Scanner;
class GenCls{
    Scanner sc = new Scanner(System.in);
    String p;
    public GenCls(){
        p="";
    }
    public GenCls(String p){
        this.p=p;
    }
    public GenCls(GenCls g ){
        this.p = g.p;
    }
    public void read(){
        
        System.out.println("Enter the Plain Text "); 
        p = sc.nextLine();
        
    }
    public void stdFmt(GenCls g){
        String s="";
        for(char ch : g.p.toCharArray()){
            if(ch>=65 && ch<=90 || ch>=97 && ch<=122){
                s += ch; 
            }
        }
        g.p ="";
        g.p +=s.toLowerCase();
        System.out.println(s.toLowerCase());
    }
}

class CeaserCypher extends GenCls{
    private int key = 3; 
    public void encryption(GenCls g){
        String s ="";
        for(char ch : g.p.toCharArray()){
            s += (char) ('a' + (ch - 'a' + key) % 26);
        }
        g.p ="";
        g.p +=s;
        System.out.println("Encryption : " + s);
    }
    public void decryption(GenCls g){
        String s ="";
        for(char ch : g.p.toCharArray()){
            s += (char) ('a' + ((ch - 'a' - key + 26) % 26));
        }
        g.p ="";
        g.p +=s;
        System.out.println("Decryption : " + s);
    }
}

class AdditiveCypher extends GenCls{
    
    private int key ;
    public AdditiveCypher(){
        key = sc.nextInt();
        key = key%26;
        
    }
    public void encryption(GenCls g){
        String s ="";
        for(char ch : g.p.toCharArray()){
            s += (char) ('a' + (ch - 'a' + key) % 26);
        }
        g.p ="";
        g.p +=s;
        System.out.println("Encryption : " + s);
    }
    public void decryption(GenCls g){
        String s ="";
        for(char ch : g.p.toCharArray()){
            s += (char) ('a' + ((ch - 'a' - key + 26) % 26));
        }
        g.p ="";
        g.p +=s;
        System.out.println("Decryption : " + s);
    }
}

class MultiplicativeCypher extends GenCls{
    
    private int key ;
    private int keyInverse;
    public MultiplicativeCypher(){
        key = sc.nextInt();
        key = key%26;
        
    }
    
    public boolean checkValidKey(){
        for(int i=1; i<=25; i++){
            if((key*i)%26==1){
                keyInverse = i;
                System.out.println("Key Inverse  : " +keyInverse);
                return true;
            }
        }
        System.out.println("Please Enter a valid key");
        return false;
    }
    public void encryption(GenCls g){
        String s ="";
        for(char ch : g.p.toCharArray()){
            s += (char) ('a' + ((ch - 'a') * key) % 26);
        }
        g.p ="";
        g.p +=s;
        System.out.println("Encryption : " + s);
    }
    public void decryption(GenCls g){
        String s ="";
        for(char ch : g.p.toCharArray()){
            s += (char) ('a' + ((ch - 'a') * keyInverse) % 26);
        }
        g.p ="";
        g.p +=s;
        System.out.println("Decryption : " + s);
    }
}

public class Cypher{
    public static void main(String args[]){
        System.out.println("Hello i am Cypher!");
        GenCls g1 = new GenCls();
        g1.read();
        g1.stdFmt(g1);
        CeaserCypher c1 = new CeaserCypher();
        c1.encryption(g1);
        c1.decryption(g1); 
        AdditiveCypher a = new AdditiveCypher();
        a.encryption(g1);
        a.decryption(g1);
        MultiplicativeCypher m= new MultiplicativeCypher();
        while(!(m.checkValidKey())) m=new MultiplicativeCypher();
        m.encryption(g1);
        m.decryption(g1);
    }
}