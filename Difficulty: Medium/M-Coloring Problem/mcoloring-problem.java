class Solution {
    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {
        // code here
        int n=adj.size();
        int [] colour=new int[n];
        
        return solve(0,adj,colour,n,m);
    }
    
    public boolean solve(int node,ArrayList<ArrayList<Integer>> adj,int[] colour,int n,int m ){
        // Base case: All nodes are successfully colored
            
            if(node==n)
            return true;
            
             // Try all possible colors
             for(int i=1;i<=m;i++){
                 if(isSafe(node,adj,colour,i)){
                     colour[node]=i;
                     
                     if(solve(node+1,adj,colour,n,m)==true)
                     return true;
                     colour[node]=0; //Backtracking
                 }
             }
             return false;
    }
    
    public boolean isSafe(int node,ArrayList<ArrayList<Integer>>adj,int[]colour,int col){
        
        // Check whether any adjacent node has the same color
        
        for(int it:adj.get(node)){
            if(colour[it]==col)
            return false;
        }
        return true;
    }
}