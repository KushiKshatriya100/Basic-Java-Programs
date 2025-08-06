package stringpack;

public class EncryptDecrypt {
    public String s;

    public EncryptDecrypt(String s) {
        this.s = s;
    }

    public String encrypt(int num) {
        StringBuilder sb = new StringBuilder(s);
        char a[] = new char[sb.length()];
        for (int i = 0; i < sb.length(); i++) {
            int x = (int) sb.charAt(i);

            if ((x + num <= (int) 'Z') || ((int) 'a' >= x + num && x + num >= (int) 'z')) {
                x = x + num;
            } else if ((((int) 'Z' <= x + num) && ((int) 'a' >= x))) { // 90>119 && 97<119
                int temp = (int) 'Z' - x;
                temp = num - temp;
                x = (int) 'A' - 1 + temp;
            } else if ((int) 'z' <= x + num) { // 122 ,119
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
        char a[] = new char[sb.length()];
        for (int i = 0; i < sb.length(); i++) {
            int x = (int) sb.charAt(i);
            if (((int) 'A' <= x - num && x - num <= (int) 'Z') || (x - num >= (int) 'a')) {
                x = x - num;
            } else if (!((int) 'A' <= x - num)) {
                int temp = x - (int) 'A';
                temp = num - temp;
                x = (int) 'Z' + 1 - temp;
            } else if (!((int) 'a' <= x - num) && !((int) 'Z' > x)) {
                int temp = x - (int) 'a';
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

// public class OwnMethod1 {
//     public static void main(String args[]) {
//         // EncryptDecrypt s = new EncryptDecrypt("abcdefghijklmnopqrstuvwxyz");
//         EncryptDecrypt s = new EncryptDecrypt("ABCDEFGHIJKLMNOPQRSTUVWXYZ");
//         // EncryptDecrypt s = new EncryptDecrypt("R");
//         String s1 = s.encrypt(3);
//         System.out.println(s1);
//         System.out.println();
//         String s2 = s.decrypt(3);
//         System.out.println(s2);

//     }
// }
