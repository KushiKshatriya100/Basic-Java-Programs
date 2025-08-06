package stringpack;

class StringOwn {
    private String s;

    public StringOwn(String s) {
        this.s = s;
    }

    public String encrypt(int num) {
        StringBuilder sb = new StringBuilder(s);
        char a[] = new char[sb.length()];
        for (int i = 0; i < sb.length(); i++) {
            int x = (int) sb.charAt(i) ;
            if(((x>=(int)'a'-num && x<=(int)'z'-num) || (x>=(int)'A'-num && x<=(int)'Z'-num))){
                x=x+num;
            }
            else if ((!((int) 'Z' >= x + num)&& !((int) 'a' <= x)) ) {   //90>119 && 97<119
                int temp = (int) 'Z' - x;
                temp = num - temp;
                x = (int) 'A' - 1 + temp;
            } else if (!((int) 'z' >= x + num)  ) {    //122 ,119
                int temp = (int) 'z' - x;
                temp = num - temp;
                x = (int) 'a' - 1 + temp;
            }
            

            sb.setCharAt(i, (char) x);
        }
        s = sb.toString();
        return s;
    }

    public String decrypt(int num) {
        StringBuilder sb = new StringBuilder(s);
        // char a[] = new char[sb.length()];
        for (int i = 0; i < sb.length(); i++) {
            int x = (int) sb.charAt(i) ;
            if(((x>=(int)'a'+num && x<=(int)'z'+num) || (x>=(int)'A'+num && x<=(int)'Z'+num))){
                x=x-num;
            }
            else if (!((int) 'A' <= x - num)   ) {
                int temp = x-(int) 'A' ;
                temp = num - temp;
                x = (int) 'Z' + 1 -temp;
            } else if (!((int) 'a' <= x - num)  && !((int) 'Z' > x) ) {
                int temp = x - (int) 'a' ;
                temp = num - temp;
                x = (int) 'z' + 1 - temp;
            }
            
            sb.setCharAt(i, (char) x);
        }
        s = sb.toString();
        return s;
    }

    public String getString() {
        return s;
    }
}

public class OwnMethod {
    public static void main(String args[]) {
        //StringOwn s = new StringOwn("abcdefghijklmnopqrstuvwxyz");
        StringOwn s = new StringOwn("ABCDEFGHIJKLMNOPQRSTUVWXYZ");
        String s1 = s.encrypt(9);
        System.out.println(s1);
        System.out.println();
        String s2 = s.decrypt(4);
        System.out.println(s2);

    }
}
