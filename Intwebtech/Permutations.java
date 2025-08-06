public class Permutations {

    public static void main(String[] args) {
        String input = "ABC";
        permute("", input);
    }

    static void permute(String prefix, String remaining) {
        if (remaining.length() == 0) {
            System.out.println(prefix);
            return;
        }

        for (int i = 0; i < remaining.length(); i++) {
            char ch = remaining.charAt(i);
            String rest = remaining.substring(0, i) + remaining.substring(i + 1);
            permute(prefix + ch, rest);
        }
    }
}
