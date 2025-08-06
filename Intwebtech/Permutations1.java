import java.util.*;

public class Permutations1 {

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        List<List<Integer>> result = new ArrayList<>();
        permute(arr, 0, result);

        for (List<Integer> perm : result) {
            System.out.println(perm);
        }
    }

    static void permute(int[] arr, int index, List<List<Integer>> result) {
        if (index == arr.length) {
            // Convert array to list and add to result
            List<Integer> current = new ArrayList<>();
            for (int num : arr) current.add(num);
            result.add(current);
            return;
        }

        for (int i = index; i < arr.length; i++) {
            swap(arr, index, i);  // Fix one element
            permute(arr, index + 1, result);  // Recurse for rest
            swap(arr, index, i);  // Backtrack
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
}
