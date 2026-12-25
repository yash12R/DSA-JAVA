class Solution {
    static int solve(int bt[]) {
        // code here
        
        Arrays.sort(bt);
        
        int t=0;
        int wttime=0;
        
        int n=bt.length;
        
        for(int i=0;i<=n-1;i++){
            
            wttime += t;
            
            t += bt[i];
        }
        return (wttime/n);
    }
}
