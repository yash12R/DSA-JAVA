class Solution {
    public ArrayList<Integer> maxMeetings(int[] s, int[] f) {
        // code here
        int n=s.length;
        int[][] arr=new int[n][3];
        
        for(int i=0;i<n;i++){
            arr[i][0]=s[i];
             arr[i][1]=f[i];
              arr[i][2]=i+1;
            
        }
        //sort accoeding to finish time
        
        Arrays.sort(arr,(a,b) -> {
            
            if(a[1]==b[1])
            return Integer.compare(a[2],b[2]);
            return Integer.compare(a[1],b[1]);
        });
        
        ArrayList<Integer> ans= new ArrayList<>();
        
        ans.add(arr[0][2]);
        
        int freetime=arr[0][1];
        
        for(int i=1;i<n;i++){
            
            if(arr[i][0] > freetime){
                ans.add(arr[i][2]);
                
                freetime=arr[i][1];
            }
        }
        // Return meeting indices in increasing order
         Collections.sort(ans);
        
        return ans;
        
        //Time Complexity	O(N log N)
        //Space Complexity	O(N)
    }
}