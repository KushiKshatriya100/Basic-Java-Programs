import java.util.Scanner;
abstract class Gen{
    String s ;
    public Gen(){
        s = new String();
    }
    public void set(Scanner sc){
        System.out.println("Enter the Plain Text : ");
        s = sc.next();
    }
    public void stdForm(){
        s = s.toLowerCase().replaceAll("[^a-z]","");
    }
    public void disp(){
        System.out.println(s);
    }
    abstract void encrypt();
    abstract void decrypt();
}
class AdditiveCipher extends Gen{
    int key;
    public AdditiveCipher(){
        key = 3;
    }
    public AdditiveCipher(int key) {
        this.key = key;
    }
    @Override
    public void encrypt(){
        StringBuffer sb =new StringBuffer();
        for(char ch : s.toCharArray()){
            sb.append((char) ('a' + (ch - 'a' + key) % 26));
        }
        s= sb.toString();
    }
    
    @Override
    public void decrypt() {
        StringBuffer sb = new StringBuffer();
        for (char ch : s.toCharArray()) {
            sb.append((char) ('a' + ((ch - 'a' - key + 26) % 26)));
        }
        s = sb.toString();
    }
}
class MultiplicativeCipher extends Gen{
    int key ;
    private int keyInv;
    public MultiplicativeCipher(){
        key = 3;
    }
    public MultiplicativeCipher(int key, Scanner sc){
        this.key = key % 26;
        this.keyInv = findInverse();
        while (this.keyInv == -1) {
            System.out.print("Invalid key (" + key + "). Enter a valid key: ");
            this.key = sc.nextInt() % 26;
            this.keyInv = findInverse();
        }
    }
    public int findInverse(){
        for (int i = 1; i < 26; i++) {
            if ((key * i) % 26 == 1)
                return i;
        }
        return -1;
    }
    
    public int getKeyInv() {
        return keyInv;
    }
    
    @Override
    public void encrypt() {
        StringBuffer sb = new StringBuffer();
        for (char ch : s.toCharArray()) {
            sb.append((char) ('a' + ((ch - 'a') * key) % 26));
        }
        s = sb.toString();
    }
    
    @Override
    public void decrypt() {
        StringBuffer sb = new StringBuffer();
        for (char ch : s.toCharArray()) {
            sb.append((char) ('a' + ((ch - 'a') * keyInv) % 26));
        }
        s = sb.toString();
    }
}


class AffineCipher extends Gen {
    int key1;
    int key2;
    int keyInv;

    public AffineCipher() {
        key1 = 3;
    }

    public AffineCipher(int key1, int key2, Scanner sc){
        this.key1 = key1 % 26;
        this.keyInv = findInverse();
        while (this.keyInv == -1) {
            System.out.print("Invalid key (" + key1 + "). Enter a valid key: ");
            this.key1 = sc.nextInt() % 26;
            this.keyInv = findInverse();
        }
    }

    public int findInverse() {
        for (int i = 1; i < 26; i++) {
            if ((key1 * i) % 26 == 1)
                return i;
        }
        return -1;
    }

    public int getKeyInv() {
        return keyInv;
    }
    
    @Override
    public void encrypt() {
        StringBuffer sb = new StringBuffer();
        for (char ch : s.toCharArray()) {
            int val = ((ch - 'a') * key1 + key2) % 26;
            sb.append((char) ('a' + val));
        }
        s = sb.toString();
    }
    
    @Override
    public void decrypt() {
        StringBuffer sb = new StringBuffer();
        for (char ch : s.toCharArray()) {
            int val = ((ch - 'a' - key2 + 26) * keyInv) % 26;
            sb.append((char) ('a' + val));
        }
        s = sb.toString();
    }
}

class Operation{
    public Operation(){
        System.out.println("Cipher Menu : ");
    }
    void cipherOperation(Scanner sc){
        int n;
        do{
            System.out.println("Enter\n1. Additive Cipher\n2. Multiplicative Cipher\n3. Affine Cipher\n4. Exit");
            n = sc.nextInt();
            Gen obj;
            switch (n) {
                case 1:
                    System.out.print("Enter Key : ");
                    obj = new AdditiveCipher(sc.nextInt());
                    internalOperation(obj,sc);
                    break;
                case 2:
                    System.out.print("Enter Key : ");
                    obj = new MultiplicativeCipher(sc.nextInt(), sc);
                    internalOperation(obj,sc);
                    break;
                case 3:
                    System.out.print("Enter Key1, Key2 : ");
                    obj = new AffineCipher(sc.nextInt(), sc.nextInt(), sc);
                    internalOperation(obj,sc);
                    break;
                case 4:
                    System.out.println("Thanks for Comming!");
                    break;
                default:
                    System.out.println("Please enter a valid choice");
                    break;
            }
            
        }while(n!=4);
    }
    void internalOperation(Gen obj, Scanner sc){

        obj.set(sc);
        obj.stdForm();
        obj.disp();
        int n ;
        do{
            System.out.println("Enter\n1. Encrypt\n2. Decrypt\n3. Exit\n");
            n = sc.nextInt();
            switch(n){
                case 1:
                    System.out.print("Encrypted : ");
                    obj.encrypt();
                    System.out.print("display : ");
                    obj.disp();
                    break;
                case 2:
                    System.out.print("Decrypted : ");
                    obj.decrypt();
                    System.out.print("display : ");
                    obj.disp();
                case 3:
                    System.out.println("Thankyou!");
                    break;
                default :
                    System.out.println("Please Enter a correct choice");
                    break;
            }
        }while(n!=3);   
        
    }
}

public class CipherProject {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        Operation op = new Operation();
        op.cipherOperation(sc);
        sc.close();
    }
}
