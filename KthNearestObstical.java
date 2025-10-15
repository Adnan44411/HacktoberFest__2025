class Solution {
    public int[] resultsArray(int[][] queries, int k) {
int n = queries.length;
        int[] results = new int[n];

        // A max-heap to keep track of the smallest k distances (inverted to use max-heap)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int i = 0; i < n; i++) {
            int x = queries[i][0];
            int y = queries[i][1];

            // Calculate the Manhattan distance from the origin
            int distance = Math.abs(x) + Math.abs(y);

            // Add the new distance to the heap
            maxHeap.add(distance);

            // If the heap size exceeds k, remove the largest distance (top of the max-heap)
            if (maxHeap.size() > k) {
                maxHeap.poll();
            }

            // If there are fewer than k obstacles, set the result to -1
            if (maxHeap.size() < k) {
                results[i] = -1;
            } else {
                // The k-th nearest distance is the largest distance in the max-heap
                results[i] = maxHeap.peek();
            }
        }

        return results;
        
    }
}
