class Solution {
    private void solve(String digits, String output, int index,
                       List<String> ans, String[] mapping) {

        // Base case
        if (index >= digits.length()) {
            ans.add(output);
            return;
        }

        int number = digits.charAt(index) - '0';
        String value = mapping[number];

        for (int i = 0; i < value.length(); i++) {
            solve(digits, output + value.charAt(i), index + 1, ans, mapping);
        }
    }

    public List<String> letterCombinations(String digits) {

         List<String> ans = new ArrayList<>();

        if (digits.length() == 0) {
            return ans;
        }

        String output = "";
        int index = 0;

        String[] mapping = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        solve(digits, output, index, ans, mapping);

        return ans;
    }
}