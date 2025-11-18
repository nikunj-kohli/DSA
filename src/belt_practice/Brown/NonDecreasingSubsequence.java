package belt_practice.Brown;
import java.util.*;

public class NonDecreasingSubsequence {
    // Function to find all non-decreasing subsequences
    public static List<List<Integer>> findSubsequences(int[] nums) {
        TreeSet<String> set = new TreeSet<>();
        backtrack(nums, 0, new ArrayList<>(), set);

        // Convert string representation back to List<Integer>
        List<List<Integer>> result = new ArrayList<>();
        for (String str : set) {
            List<Integer> list = new ArrayList<>();
            for (String s : str.split(",")) {
                if (!s.isEmpty())
                    list.add(Integer.parseInt(s));
            }
            result.add(list);
        }
        return result;
    }

    // Helper function to perform backtracking
    private static void backtrack(int[] nums, int index, List<Integer> path, Set<String> set) {
        if (path.size() >= 2) {
            StringBuilder sb = new StringBuilder();
            for (int num : path) {
                sb.append(num).append(",");
            }
            set.add(sb.toString());
        }

        for (int i = index; i < nums.length; i++) {
            if (path.isEmpty() || nums[i] >= path.get(path.size() - 1)) {
                path.add(nums[i]);
                backtrack(nums, i + 1, path, set);
                path.remove(path.size() - 1);
            }
        }
    }

    // Provided main method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // Input size of the array
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt(); // Input array elements
        }

        // Get the subsequences
        List<List<Integer>> subsequences = findSubsequences(nums);

        // Print the sorted subsequences
        for (List<Integer> seq : subsequences) {
            for (int num : seq) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
