class Solution {
    public ArrayList<Integer> jobSequencing(int[] deadline, int[] profit) {
        // code here
        
        
        int n = deadline.length;
                int[][] jobs = new int[n][2];

                for (int i = 0; i < n; i++) {
                    jobs[i][0] = deadline[i];
                    jobs[i][1] = profit[i];
                }

                // Sort jobs in descending order of profit
                Arrays.sort(jobs, (a, b) -> Integer.compare(b[1], a[1]));

                TreeSet<Integer> slots = new TreeSet<>();

                for (int i = 1; i <= n; i++) {
                    slots.add(i);
                }

                int cnt = 0;
                int totalProfit = 0;

                for (int i = 0; i < n; i++) {

                    // Find the latest available slot before or at deadline
                    Integer slot = slots.floor(jobs[i][0]);

                    if (slot != null) {
                        cnt++;
                        totalProfit += jobs[i][1];
                        slots.remove(slot);
                    }
                }

                ArrayList<Integer> ans = new ArrayList<>();
                ans.add(cnt);
                ans.add(totalProfit);

                return ans;
    }
}