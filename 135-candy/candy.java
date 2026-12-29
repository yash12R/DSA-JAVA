class Solution {
    public int candy(int[] ratings) {
        
        int n=ratings.length;

        int sum=1;
        int i=1;

        while(i<n){
            if(ratings[i]==ratings[i-1]){
                sum=sum+1;
                i++;
                continue;

            }

             int peak=1;

         while(i<n && ratings[i] > ratings[i-1]){
            peak++;
            sum+=peak;
            i++;
         }

         int down=1;

         while(i<n && ratings[i] < ratings[i-1]){

            down++;
            sum += down;
            i++;
         }
             sum -= Math.min(peak-1, down-1);
        }
        

         return sum;
    }
    //Time Complexity: O(n)

    //Space Complexity: O(1)
}