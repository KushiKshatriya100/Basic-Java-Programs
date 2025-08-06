package stringpack;

public class Pattern {
    String s;
    int count;

    public Pattern(String s) {
        this.s = s;
        this.count = 0;
    }

    public int countPattern(String str1, int num, String str2) {
        boolean flag;
        int k;
        int totalLength = str1.length() + num + str2.length(); 
        for (int i = 0; i <= s.length() - totalLength; i++) {
            k = 0;
            flag = true;
            for (int j = i; j < i + totalLength; j++) {
                if (k < str1.length()) {
                    if (s.charAt(j) != str1.charAt(k)) {
                        flag = false;
                        break;
                    }
                } else if (k < str1.length() + num) {
                    if (s.charAt(j) != s.charAt(j)) {  
                        flag = false;
                        break;
                    }
                } else {
                    if (s.charAt(j) != str2.charAt(k - str1.length() - num)) {
                        flag = false;
                        break;
                    }
                }
                k++;
            }
            
            if (flag) {
                count++;
            }
        }

        return count;
    }
}

// public class Assignment {
//     public static void main(String[] args) {
//         Pattern p = new Pattern("abc123abc13223abc153abc");
//         int c = p.countPattern("abc", 3, "abc");
//         System.out.println(c);  
//     }
// }
