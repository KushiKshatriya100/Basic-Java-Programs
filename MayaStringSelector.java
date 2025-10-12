import java.util.*;

public class MayaStringSelector {

    static class StringData {
        String text;
        int cost;
        int worth;

        public StringData(String text, int cost) {
            this.text = text;
            this.cost = cost;
            this.worth = computeWorth(text);
        }

        private int computeWorth(String s) {
            int sum = 0;
            for (char c : s.toCharArray()) {
                sum += (int) c;
            }
            return sum;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number");
        int N = sc.nextInt();
        int M = sc.nextInt();
        sc.nextLine();

        String[] strings = sc.nextLine().split(" ");
        int[] costs = Arrays.stream(sc.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        Map<String, Integer> stringIndexMap = new HashMap<>();
        StringData[] stringData = new StringData[N];

        for (int i = 0; i < N; i++) {
            stringData[i] = new StringData(strings[i], costs[i]);
            stringIndexMap.put(strings[i], i);
        }

        
        boolean[][] contradiction = new boolean[N][N];

        for (int i = 0; i < M; i++) {
            String a = sc.next();
            String b = sc.next();
            int idxA = stringIndexMap.get(a);
            int idxB = stringIndexMap.get(b);
            contradiction[idxA][idxB] = true;
            contradiction[idxB][idxA] = true;
        }

        int budget = sc.nextInt();
        sc.close();

        int maxWorth = 0;

        // Try all subsets using bitmasking
        for (int mask = 0; mask < (1 << N); mask++) {
            int totalCost = 0;
            int totalWorth = 0;
            boolean valid = true;

            // Check if current subset is valid
            outer: for (int i = 0; i < N; i++) {
                if ((mask & (1 << i)) != 0) {
                    totalCost += stringData[i].cost;
                    if (totalCost > budget) {
                        valid = false;
                        break;
                    }

                    // Check for contradictions with already selected strings
                    for (int j = i + 1; j < N; j++) {
                        if ((mask & (1 << j)) != 0 && contradiction[i][j]) {
                            valid = false;
                            break outer;
                        }
                    }

                    totalWorth += stringData[i].worth;
                }
            }

            if (valid) {
                maxWorth = Math.max(maxWorth, totalWorth);
            }
        }

        System.out.println(maxWorth);
    }
}
