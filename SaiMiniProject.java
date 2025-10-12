import java.io.*;
import java.util.*;

public class SaiMiniProject {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();

        int balance = Integer.parseInt(br.readLine().trim()); // initial balance
        int n = Integer.parseInt(br.readLine().trim()); // number of operations

        Transaction txn = new Transaction(balance);

        for (int i = 0; i < n; i++) {
            String line = br.readLine().trim();
            String[] parts = line.split(" ");
            String op = parts[0];
            Integer value = (parts.length > 1) ? Integer.parseInt(parts[1]) : null;

            String result = txn.process(op, value);
            if (result != null) {
                out.append(result).append("\n"); // collect read outputs
            }
        }

        System.out.print(out.toString()); // print once
    }
}

class Transaction {
    private int balance;
    private final int[] transactionEffects = new int[55]; // max 50 transactions
    private int tCount = 0;
    private final int[] commitHistory = new int[55]; // max 50 commits
    private int cCount = 0;

    public Transaction(int initialBalance) {
        this.balance = initialBalance;
    }

    public String process(String op, Integer value) {
        switch (op) {
            case "read":
                return String.valueOf(balance);

            case "credit":
                balance += value;
                transactionEffects[tCount++] = value;
                break;

            case "debit":
                balance -= value;
                transactionEffects[tCount++] = -value;
                break;

            case "abort":
                int idx = value - 1;
                if (idx >= 0 && idx < tCount && transactionEffects[idx] != 0) {
                    balance -= transactionEffects[idx];
                    transactionEffects[idx] = 0; // mark as aborted
                }
                break;

            case "commit":
                commitHistory[cCount++] = balance;
                tCount = 0; // reset transactions
                break;

            case "rollback":
                int commitIdx = value - 1;
                if (commitIdx >= 0 && commitIdx < cCount) {
                    balance = commitHistory[commitIdx];
                    cCount = commitIdx + 1; // discard later commits
                }
                break;
        }
        return null;
    }
}
