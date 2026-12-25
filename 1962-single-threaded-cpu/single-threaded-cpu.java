class Solution {
    public int[] getOrder(int[][] tasks) {
        int n = tasks.length;
        int[] ans = new int[n];
        Integer[] arr = new Integer[n];

        for (int i = 0; i < n; i++)
            arr[i] = i;

        // Sort according to arrival time
        Arrays.sort(arr, (a, b) -> tasks[a][0] - tasks[b][0]);

        // Select task with minimum burst time
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) ->
            tasks[a][1] == tasks[b][1] ? a - b :
            tasks[a][1] - tasks[b][1]);

        long t = 0;
        int i = 0, k = 0;

        while (k < n) {
            if (pq.isEmpty())
                t = Math.max(t, tasks[arr[i]][0]);

            while (i < n && tasks[arr[i]][0] <= t)
                pq.offer(arr[i++]);

            int idx = pq.poll();
            t += tasks[idx][1];
            ans[k++] = idx;
        }

        return ans;
    }

    
}