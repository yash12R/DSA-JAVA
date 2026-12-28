class Solution {
    public int minPlatform(int arr[], int dep[]) {
        //  code here
        
        Arrays.sort(arr);
        Arrays.sort(dep);
        
        int n=arr.length;
         int i=0,j=0,cnt=0,maxcnt=0;
         
         while(i<n){
             if(arr[i]<=dep[j]){
                 
                 cnt++;
                 i++;
             }
             else{
                 
                 cnt--;
                 j++;
             }
             maxcnt=Math.max(maxcnt,cnt);
             
         }
         return maxcnt;
         
         //Time Complexity: O(n log n)
         //Space Complexity: O(1)
         
    }
}
