package daapack;
public class Toh {

    // Method to generate permutations
    public static void Perm(int[] a, int k, int n) {
        if (k == n) {
            // Print the permutation
            for (int i = 0; i < n; i++) {
                System.out.print(a[i] + " ");
            }
            System.out.println();
        } else {
            for (int i = k; i < n; i++) {
                // Swap elements at positions k and i
                int temp = a[k];
                a[k] = a[i];
                a[i] = temp;
                // Recur for the next element
                Perm(a, k + 1, n);
                // Swap back (backtrack)
                temp = a[k];
                a[k] = a[i];
                a[i] = temp;
            }
        }
    }

    public static void main(String[] args) {
        // Example usage
        int[] arr = {1, 2};
        Perm(arr, 0, arr.length);
    }
}
