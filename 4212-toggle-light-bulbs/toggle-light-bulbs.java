class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        boolean[] arr = new boolean[101];
        
        // Toggle the state of each bulb
        for (int bulb : bulbs) {
            arr[bulb] = !arr[bulb];
        }
        
       
       
        List<Integer> ans = new ArrayList<>();
        
        // Collect all bulbs that are ON
       
       
        for (int i = 1; i <= 100; i++) {
            if (arr[i]) {
                ans.add(i);
            }
        }
        
        return ans;
    }
}