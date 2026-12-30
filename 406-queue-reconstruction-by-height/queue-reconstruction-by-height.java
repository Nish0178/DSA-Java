import java.util.*;

class Solution {
    public int[][] reconstructQueue(int[][] people) {

        // Sort by height descending.
        // If height is same, sort k ascending.
        Arrays.sort(people, (a, b) -> {
            if (a[0] != b[0]) {
                return Integer.compare(b[0], a[0]);
            }
            return Integer.compare(a[1], b[1]);
        });

        List<int[]> queue = new ArrayList<>();

        // Insert each person at their k-th position
        for (int[] person : people) {
            queue.add(person[1], person);
        }

        return queue.toArray(new int[people.length][2]);
    }
}