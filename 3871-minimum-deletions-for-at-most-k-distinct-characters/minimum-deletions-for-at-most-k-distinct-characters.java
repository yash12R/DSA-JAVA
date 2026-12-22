class Solution {
    public int minDeletion(String s, int k) {
          int[] freq = new int[26];
        int distinct = 0;
        int count = 0;

        // Count frequency of each character
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

          // Count distinct characters
        for (int f : freq) {
            if (f > 0)
                distinct++;
        }
         Arrays.sort(freq);

          // Remove characters with minimum frequency
        for (int f : freq) {
            if (distinct <= k)
                break;

            if (f > 0) {
                count += f;
                distinct--;
            }
        }

        return count;

            //Time Complexity	O(N + 26 log 26) ≈ O(N)
            // Auxiliary Space Complexity	O(1)*
    }
}