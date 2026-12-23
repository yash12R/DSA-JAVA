class Solution {
    public double fractionalKnapsack(int[] val, int[] wt, int capacity) {
        // code here
        
        int n = val.length;
               Integer[] order = new Integer[n];

               for (int i = 0; i < n; i++) {
                   order[i] = i;
               }

               java.util.Arrays.sort(order, (a, b) -> Double.compare(
                   (double) val[b] / wt[b],
                   (double) val[a] / wt[a]
               ));

               double totalVal = 0;

               for (int i : order) {

                   if (wt[i] <= capacity) {
                       totalVal += val[i];
                       capacity -= wt[i];
                   }

                   else {
                       totalVal += (double) val[i] * capacity / wt[i];
                       break;
                   }
               }

               return Math.round(totalVal * 1000000) / 1000000.0;
    }
}